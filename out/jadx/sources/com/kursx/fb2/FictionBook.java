package com.kursx.fb2;

import com.json.C13832nb;
import com.kursx.fb2.type.NotesBodyType;
import io.appmetrica.analytics.BuildConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes8.dex */
public class FictionBook {

    /* JADX INFO: renamed from: a */
    protected Xmlns[] f104997a;

    /* JADX INFO: renamed from: b */
    protected Description f104998b;

    /* JADX INFO: renamed from: c */
    protected List f104999c = new ArrayList();

    /* JADX INFO: renamed from: d */
    protected Map f105000d;

    /* JADX INFO: renamed from: e */
    public String f105001e;

    public FictionBook(File file) throws ParserConfigurationException, SAXException, IOException {
        boolean z2;
        Document document;
        boolean z3;
        this.f105001e = C13832nb.f102272N;
        DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        FileInputStream fileInputStream = new FileInputStream(file);
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            String strTrim = bufferedReader.readLine().trim();
            z2 = !strTrim.startsWith("<");
            while (!strTrim.contains("?>")) {
                try {
                    strTrim = strTrim + "\n" + bufferedReader.readLine().trim();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
            String strSubstring = strTrim.substring(strTrim.indexOf("encoding") + 8);
            String strSubstring2 = strSubstring.substring(strSubstring.indexOf("\"") + 1);
            this.f105001e = strSubstring2.substring(0, strSubstring2.indexOf("\"")).toLowerCase();
            bufferedReader.close();
        } catch (Exception e4) {
            e = e4;
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            String line = bufferedReader2.readLine();
            if (line != null && line.contains("<")) {
                line = line.substring(line.indexOf("<"));
            }
            while (line != null) {
                sb.append(line);
                line = bufferedReader2.readLine();
            }
            bufferedReader2.close();
            document = documentBuilderNewDocumentBuilder.parse(new InputSource(new StringReader(sb.toString())));
        } else {
            document = documentBuilderNewDocumentBuilder.parse(new InputSource(new InputStreamReader(fileInputStream, this.f105001e)));
        }
        m99296i(document);
        this.f104998b = new Description(document);
        NodeList elementsByTagName = document.getElementsByTagName("body");
        if (elementsByTagName.getLength() == 0) {
            throw new ParserConfigurationException("Body didn't found");
        }
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            NamedNodeMap attributes = elementsByTagName.item(i3).getAttributes();
            int i4 = 0;
            while (true) {
                if (i4 >= attributes.getLength()) {
                    z3 = false;
                    break;
                } else {
                    if (attributes.item(i4).getNodeName().equals("name")) {
                        z3 = true;
                        break;
                    }
                    i4++;
                }
            }
            if (z3) {
                this.f104999c.add(new NotesBody(elementsByTagName.item(i3)));
            } else {
                this.f104999c.add(new Body(elementsByTagName.item(i3)));
            }
        }
        NodeList elementsByTagName2 = document.getElementsByTagName(BuildConfig.SDK_DEPENDENCY);
        for (int i5 = 0; i5 < elementsByTagName2.getLength(); i5++) {
            if (this.f105000d == null) {
                this.f105000d = new HashMap();
            }
            Binary binary = new Binary(elementsByTagName2.item(i5));
            this.f105000d.put(binary.mo99279b().replace("#", ""), binary);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private Body m99288d(String str) {
        for (int i3 = 1; i3 < this.f104999c.size(); i3++) {
            Body body = (Body) this.f104999c.get(i3);
            if (((NotesBodyType) body).name().equals(str)) {
                return body;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Annotation m99289a() {
        return this.f104998b.m99285c().m99321a();
    }

    /* JADX INFO: renamed from: b */
    public Map m99290b() {
        Map map = this.f105000d;
        return map == null ? new HashMap() : map;
    }

    /* JADX INFO: renamed from: c */
    public Body m99291c() {
        return (Body) this.f104999c.get(0);
    }

    /* JADX INFO: renamed from: e */
    public Description m99292e() {
        return this.f104998b;
    }

    /* JADX INFO: renamed from: f */
    public String m99293f() {
        return this.f104998b.m99285c().m99325e();
    }

    /* JADX INFO: renamed from: g */
    public Body m99294g() {
        return m99288d("notes");
    }

    /* JADX INFO: renamed from: h */
    public String m99295h() {
        return this.f104998b.m99285c().m99323c();
    }

    /* JADX INFO: renamed from: i */
    protected void m99296i(Document document) {
        NodeList elementsByTagName = document.getElementsByTagName("FictionBook");
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            NamedNodeMap attributes = elementsByTagName.item(i3).getAttributes();
            for (int i4 = 0; i4 < attributes.getLength(); i4++) {
                arrayList.add(attributes.item(i4));
            }
        }
        m99297j(arrayList);
    }

    /* JADX INFO: renamed from: j */
    protected void m99297j(ArrayList arrayList) {
        this.f104997a = new Xmlns[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f104997a[i3] = new Xmlns((Node) arrayList.get(i3));
        }
    }
}
