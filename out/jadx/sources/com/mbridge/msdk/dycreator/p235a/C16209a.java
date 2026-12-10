package com.mbridge.msdk.dycreator.p235a;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16209a {

    /* JADX INFO: renamed from: f */
    private static final Class[] f122105f = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: g */
    private static final HashMap<String, Constructor> f122106g = new HashMap<>();

    /* JADX INFO: renamed from: j */
    private static String f122107j = "com.mbridge.msdk.dycreator.baseview.MB";

    /* JADX INFO: renamed from: a */
    protected final Context f122108a;

    /* JADX INFO: renamed from: c */
    private a f122110c;

    /* JADX INFO: renamed from: d */
    private b f122111d;

    /* JADX INFO: renamed from: h */
    private HashMap<String, Boolean> f122113h;

    /* JADX INFO: renamed from: i */
    private long f122114i;

    /* JADX INFO: renamed from: b */
    private final boolean f122109b = true;

    /* JADX INFO: renamed from: e */
    private final Object[] f122112e = new Object[2];

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.a.a$a */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        View m111718a(String str, Context context, AttributeSet attributeSet);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.a.a$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean m111719a(Class cls);
    }

    public C16209a(Context context) {
        this.f122108a = context;
    }

    /* JADX INFO: renamed from: a */
    private View m111710a(String str, AttributeSet attributeSet) {
        if (str.equals(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        PrintStream printStream = System.out;
        printStream.println("******** Creating view: " + str);
        try {
            a aVar = this.f122110c;
            View viewM111718a = aVar == null ? null : aVar.m111718a(str, this.f122108a, attributeSet);
            if (viewM111718a == null) {
                if (-1 == str.indexOf(46)) {
                    viewM111718a = (str.equals("MBStarLevelLayoutView") || str.equals("LuckPan")) ? m111711a(str, "", attributeSet) : m111711a(str, f122107j, attributeSet);
                } else {
                    viewM111718a = m111711a(str, (String) null, attributeSet);
                }
            }
            printStream.println("Created view is: " + viewM111718a);
            return viewM111718a;
        } catch (InflateException e3) {
            throw e3;
        } catch (ClassNotFoundException e4) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException.initCause(e4);
            throw inflateException;
        } catch (Exception e5) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e5);
            throw inflateException2;
        }
    }

    /* JADX INFO: renamed from: a */
    private View m111711a(String str, String str2, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        String str3;
        String str4;
        HashMap<String, Constructor> map = f122106g;
        Constructor<?> constructor = map.get(str);
        Class<?> clsLoadClass = null;
        try {
            if (constructor == null) {
                ClassLoader classLoader = this.f122108a.getClassLoader();
                if (str2 != null) {
                    str4 = str2 + str;
                } else {
                    str4 = str;
                }
                clsLoadClass = classLoader.loadClass(str4);
                b bVar = this.f122111d;
                if (bVar != null && clsLoadClass != null && !bVar.m111719a(clsLoadClass)) {
                    m111715b(str, str2, attributeSet);
                }
                constructor = clsLoadClass.getConstructor(f122105f);
                map.put(str, constructor);
            } else if (this.f122111d != null) {
                Boolean bool = this.f122113h.get(str);
                if (bool == null) {
                    ClassLoader classLoader2 = this.f122108a.getClassLoader();
                    if (str2 != null) {
                        str3 = str2 + str;
                    } else {
                        str3 = str;
                    }
                    clsLoadClass = classLoader2.loadClass(str3);
                    boolean z2 = clsLoadClass != null && this.f122111d.m111719a(clsLoadClass);
                    this.f122113h.put(str, Boolean.valueOf(z2));
                    if (!z2) {
                        m111715b(str, str2, attributeSet);
                    }
                } else if (bool.equals(Boolean.FALSE)) {
                    m111715b(str, str2, attributeSet);
                }
            }
            Object[] objArr = this.f122112e;
            objArr[1] = attributeSet;
            return (View) constructor.newInstance(objArr);
        } catch (ClassNotFoundException e3) {
            throw e3;
        } catch (NoSuchMethodException e4) {
            StringBuilder sb = new StringBuilder();
            sb.append(attributeSet.getPositionDescription());
            sb.append(": Error inflating class ");
            if (str2 != null) {
                str = str2 + str;
            }
            sb.append(str);
            InflateException inflateException = new InflateException(sb.toString());
            inflateException.initCause(e4);
            throw inflateException;
        } catch (Exception e5) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(attributeSet.getPositionDescription());
            sb2.append(": Error inflating class ");
            sb2.append(clsLoadClass == null ? "<unknown>" : clsLoadClass.getName());
            InflateException inflateException2 = new InflateException(sb2.toString());
            inflateException2.initCause(e5);
            throw inflateException2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View] */
    /* JADX INFO: renamed from: a */
    private View m111712a(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z2) {
        int next;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        synchronized (this.f122112e) {
            try {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                this.f122112e[0] = this.f122108a;
                do {
                    try {
                        next = xmlPullParser.next();
                        if (next == 2) {
                            break;
                        }
                    } catch (IOException e3) {
                        InflateException inflateException = new InflateException(xmlPullParser.getPositionDescription() + ": " + e3.getMessage());
                        inflateException.initCause(e3);
                        throw inflateException;
                    } catch (XmlPullParserException e4) {
                        InflateException inflateException2 = new InflateException(e4.getMessage());
                        inflateException2.initCause(e4);
                        throw inflateException2;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
                }
                String name = xmlPullParser.getName();
                PrintStream printStream = System.out;
                printStream.println("**************************");
                printStream.println("Creating root view: " + name);
                printStream.println("**************************");
                if (!"merge".equals(name)) {
                    View viewM111710a = m111710a(name, attributeSetAsAttributeSet);
                    if (viewGroup != 0) {
                        printStream.println("Creating params from root: " + ((Object) viewGroup));
                        layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(attributeSetAsAttributeSet);
                        if (!z2) {
                            viewM111710a.setLayoutParams(layoutParamsGenerateLayoutParams);
                        }
                    } else {
                        layoutParamsGenerateLayoutParams = null;
                    }
                    printStream.println("-----> start inflating children");
                    m111714a(xmlPullParser, viewM111710a, attributeSetAsAttributeSet);
                    printStream.println("-----> done inflating children");
                    if (viewGroup != 0 && z2) {
                        viewGroup.addView(viewM111710a, layoutParamsGenerateLayoutParams);
                    }
                    if (viewGroup == 0 || !z2) {
                        viewGroup = viewM111710a;
                    }
                } else {
                    if (viewGroup == 0 || !z2) {
                        throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
                    }
                    m111714a(xmlPullParser, (View) viewGroup, attributeSetAsAttributeSet);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return viewGroup;
    }

    /* JADX INFO: renamed from: a */
    private XmlPullParser m111713a(String str) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setInput(new FileInputStream(str), C13832nb.f102272N);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return xmlPullParserNewPullParser;
    }

    /* JADX INFO: renamed from: a */
    private void m111714a(XmlPullParser xmlPullParser, View view, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int next;
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next2 = xmlPullParser.next();
            if ((next2 == 3 && xmlPullParser.getDepth() <= depth) || next2 == 1) {
                return;
            }
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                if ("requestFocus".equals(name)) {
                    view.requestFocus();
                    int depth2 = xmlPullParser.getDepth();
                    do {
                        next = xmlPullParser.next();
                        if (next == 3 && xmlPullParser.getDepth() <= depth2) {
                            break;
                        }
                    } while (next != 1);
                } else if ("include".equals(name)) {
                    if (xmlPullParser.getDepth() == 0) {
                        throw new InflateException("<include /> cannot be the root element");
                    }
                    m111716b(xmlPullParser, view, attributeSet);
                } else {
                    if ("merge".equals(name)) {
                        throw new InflateException("<merge /> must be the root element");
                    }
                    View viewM111710a = m111710a(name, attributeSet);
                    ViewGroup viewGroup = (ViewGroup) view;
                    ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(attributeSet);
                    m111714a(xmlPullParser, viewM111710a, attributeSet);
                    viewGroup.addView(viewM111710a, layoutParamsGenerateLayoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m111715b(String str, String str2, AttributeSet attributeSet) {
        StringBuilder sb = new StringBuilder();
        sb.append(attributeSet.getPositionDescription());
        sb.append(": Class not allowed to be inflated ");
        if (str2 != null) {
            str = str2 + str;
        }
        sb.append(str);
        throw new InflateException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    private void m111716b(XmlPullParser xmlPullParser, View view, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int next;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        int next2;
        if (!(view instanceof ViewGroup)) {
            throw new InflateException("<include /> can only be used inside of a ViewGroup");
        }
        int attributeResourceValue = attributeSet.getAttributeResourceValue(null, TtmlNode.TAG_LAYOUT, 0);
        if (attributeResourceValue == 0) {
            String attributeValue = attributeSet.getAttributeValue(null, TtmlNode.TAG_LAYOUT);
            if (attributeValue == null) {
                throw new InflateException("You must specifiy a layout in the include tag: <include layout=\"@layout/layoutID\" />");
            }
            throw new InflateException("You must specifiy a valid layout reference. The layout ID " + attributeValue + " is not valid.");
        }
        XmlResourceParser layout = this.f122108a.getResources().getLayout(attributeResourceValue);
        try {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
            do {
                next = layout.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(layout.getPositionDescription() + ": No start tag found!");
            }
            String name = layout.getName();
            if ("merge".equals(name)) {
                m111714a(layout, view, attributeSetAsAttributeSet);
            } else {
                View viewM111710a = m111710a(name, attributeSetAsAttributeSet);
                ViewGroup viewGroup = (ViewGroup) view;
                try {
                    layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(attributeSet);
                    if (layoutParamsGenerateLayoutParams != null) {
                        viewM111710a.setLayoutParams(layoutParamsGenerateLayoutParams);
                    }
                } catch (RuntimeException unused) {
                    layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(attributeSetAsAttributeSet);
                    if (layoutParamsGenerateLayoutParams != null) {
                    }
                    m111714a(layout, viewM111710a, attributeSetAsAttributeSet);
                    viewGroup.addView(viewM111710a);
                }
                m111714a(layout, viewM111710a, attributeSetAsAttributeSet);
                viewGroup.addView(viewM111710a);
            }
            layout.close();
            int depth = xmlPullParser.getDepth();
            do {
                next2 = xmlPullParser.next();
                if (next2 == 3 && xmlPullParser.getDepth() <= depth) {
                    return;
                }
            } while (next2 != 1);
        } catch (Throwable th) {
            layout.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m111717a(String str, ViewGroup viewGroup) {
        boolean z2 = viewGroup != null;
        this.f122114i = System.currentTimeMillis();
        System.out.println("INFLATING from resource: " + str);
        return m111712a(m111713a(str), viewGroup, z2);
    }
}
