package com.purchase.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.purchase.dto.PurchaseOrderRequest;
import com.purchase.entity.Buyer;
import com.purchase.entity.Product;
import com.purchase.entity.PurchaseOrder;
import com.purchase.entity.PurchaseOrderItem;
import com.purchase.entity.Supplier;
import com.purchase.repository.BuyerRepository;
import com.purchase.repository.ProductRepository;
import com.purchase.repository.PurchaseOrderItemRepository;
import com.purchase.repository.PurchaseOrderRepository;
import com.purchase.repository.SupplierRepository;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepository poRepo;

    @Autowired
    private PurchaseOrderItemRepository itemRepo;

    @Autowired
    private BuyerRepository buyerRepo;

    @Autowired
    private SupplierRepository supplierRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private EmailService emailService;

    public PurchaseOrder create(PurchaseOrderRequest request) {

        PurchaseOrder po = new PurchaseOrder();
        po.setBuyerId(request.getBuyerId());
        po.setSupplierId(request.getSupplierId());

        List<PurchaseOrderItem> itemList = new ArrayList<>();
        double total = 0;

        for (PurchaseOrderRequest.OrderItem item : request.getItems()) {
            Product product = productRepo.findById(item.getProductId()).orElseThrow();

            PurchaseOrderItem poi = new PurchaseOrderItem();
            poi.setProductId(item.getProductId());
            poi.setQuantity(item.getQuantity());
            double lineTotal = product.getUnitPrice() * item.getQuantity();
            poi.setLineTotal(lineTotal);
            poi.setPurchaseOrder(po);
            itemList.add(poi);

            total += lineTotal;
        }

        po.setItems(itemList);
        po.setTotalAmount(total);

        PurchaseOrder savedPo = poRepo.save(po);
        itemRepo.saveAll(itemList);

        Buyer buyer = buyerRepo.findById(request.getBuyerId()).orElseThrow();
        Supplier supplier = supplierRepo.findById(request.getSupplierId()).orElseThrow();

        // HTML email template
        StringBuilder html = new StringBuilder();
        html.append("""
            <html>
            <body style='font-family: Arial, sans-serif;'>
                <img src='cid:bannerImage' style='width:100%; height:150px; object-fit:cover;' />
                <h2 style='color:#2c3e50;'>Purchase Order Details</h2>
        """);

        html.append("<p><b>PO Number:</b> " + savedPo.getId() + "</p>");
        html.append("<p><b>Buyer:</b> " + buyer.getName() + " (" + buyer.getEmail() + ")</p>");

        html.append("""
            <br/>
            <h3>Items</h3>
            <table border='1' cellpadding='8' cellspacing='0' style='border-collapse: collapse; width:100%;'>
                <tr style='background:#f2f2f2;'>
                    <th>Product</th>
                    <th>Quantity</th>
                    <th>Unit Price</th>
                    <th>Line Total</th>
                </tr>
        """);

        for (PurchaseOrderItem item : itemList) {
            Product product = productRepo.findById(item.getProductId()).orElseThrow();
            html.append("<tr>");
            html.append("<td>" + product.getName() + "</td>");
            html.append("<td>" + item.getQuantity() + "</td>");
            html.append("<td>₹" + product.getUnitPrice() + "</td>");
            html.append("<td>₹" + item.getLineTotal() + "</td>");
            html.append("</tr>");
        }
        
        html.append(
        	    "<tr>" +
        	        "<td colspan='4' style='text-align:right; font-weight:bold; font-size:16px; border:0;'>" +
        	            "Total Amount: ₹" + savedPo.getTotalAmount() +
        	        "</td>" +
        	    "</tr>"
        	);

        
        
        html.append("""
            </table>
            <br/><br/>
            <p style='color:gray;'>This is an automated system email. Do not reply.</p>
            </body>
            </html>
        """);

        emailService.sendHtmlEmail(
                supplier.getEmail(),
                "New Purchase Order #" + savedPo.getId(),
                html.toString()
        );

        return savedPo;
    }

    public PurchaseOrder getById(Long id) {
        return poRepo.findById(id).orElseThrow();
    }
}
