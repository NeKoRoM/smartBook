package com.kursx.fb2;

import java.util.ArrayList;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes14.dex */
public class Person {

    /* JADX INFO: renamed from: a */
    protected String f105012a;

    /* JADX INFO: renamed from: b */
    protected String f105013b;

    /* JADX INFO: renamed from: c */
    protected String f105014c;

    /* JADX INFO: renamed from: d */
    protected String f105015d;

    /* JADX INFO: renamed from: e */
    protected String f105016e;

    /* JADX INFO: renamed from: f */
    protected ArrayList f105017f;

    /* JADX INFO: renamed from: g */
    protected ArrayList f105018g;

    Person(Node node) {
        NodeList childNodes = node.getChildNodes();
        for (int i3 = 0; i3 < childNodes.getLength(); i3++) {
            Node nodeItem = childNodes.item(i3);
            String nodeName = nodeItem.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "first-name":
                    this.f105013b = nodeItem.getTextContent();
                    break;
                case "id":
                    this.f105012a = nodeItem.getTextContent();
                    break;
                case "nickname":
                    this.f105016e = nodeItem.getTextContent();
                    break;
                case "email":
                    if (this.f105018g == null) {
                        this.f105018g = new ArrayList();
                    }
                    this.f105018g.add(nodeItem.getTextContent());
                    break;
                case "middle-name":
                    this.f105014c = nodeItem.getTextContent();
                    break;
                case "last-name":
                    this.f105015d = nodeItem.getTextContent();
                    break;
                case "home-page":
                    if (this.f105017f == null) {
                        this.f105017f = new ArrayList();
                    }
                    this.f105017f.add(nodeItem.getTextContent());
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m99304a() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.f105013b == null) {
            str = "";
        } else {
            str = this.f105013b + " ";
        }
        sb.append(str);
        if (this.f105014c == null) {
            str2 = "";
        } else {
            str2 = this.f105014c + " ";
        }
        sb.append(str2);
        String str3 = this.f105015d;
        sb.append(str3 != null ? str3 : "");
        return sb.toString();
    }
}
