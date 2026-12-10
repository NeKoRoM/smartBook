package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class StateSet {

    /* JADX INFO: renamed from: a */
    int f34861a = -1;

    /* JADX INFO: renamed from: b */
    int f34862b = -1;

    /* JADX INFO: renamed from: c */
    int f34863c = -1;

    /* JADX INFO: renamed from: d */
    private SparseArray f34864d = new SparseArray();

    /* JADX INFO: renamed from: e */
    private SparseArray f34865e = new SparseArray();

    /* JADX INFO: renamed from: f */
    private ConstraintsChangedListener f34866f = null;

    static class State {

        /* JADX INFO: renamed from: a */
        int f34867a;

        /* JADX INFO: renamed from: b */
        ArrayList f34868b = new ArrayList();

        /* JADX INFO: renamed from: c */
        int f34869c;

        /* JADX INFO: renamed from: d */
        boolean f34870d;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.f34869c = -1;
            this.f34870d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34257A9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34269B9) {
                    this.f34867a = typedArrayObtainStyledAttributes.getResourceId(index, this.f34867a);
                } else if (index == R.styleable.f34281C9) {
                    this.f34869c = typedArrayObtainStyledAttributes.getResourceId(index, this.f34869c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f34869c);
                    context.getResources().getResourceName(this.f34869c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.f34870d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        void m26219a(Variant variant) {
            this.f34868b.add(variant);
        }

        /* JADX INFO: renamed from: b */
        public int m26220b(float f3, float f4) {
            for (int i3 = 0; i3 < this.f34868b.size(); i3++) {
                if (((Variant) this.f34868b.get(i3)).m26221a(f3, f4)) {
                    return i3;
                }
            }
            return -1;
        }
    }

    static class Variant {

        /* JADX INFO: renamed from: a */
        float f34871a;

        /* JADX INFO: renamed from: b */
        float f34872b;

        /* JADX INFO: renamed from: c */
        float f34873c;

        /* JADX INFO: renamed from: d */
        float f34874d;

        /* JADX INFO: renamed from: e */
        int f34875e;

        /* JADX INFO: renamed from: f */
        boolean f34876f;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.f34871a = Float.NaN;
            this.f34872b = Float.NaN;
            this.f34873c = Float.NaN;
            this.f34874d = Float.NaN;
            this.f34875e = -1;
            this.f34876f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34675ka);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34687la) {
                    this.f34875e = typedArrayObtainStyledAttributes.getResourceId(index, this.f34875e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f34875e);
                    context.getResources().getResourceName(this.f34875e);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.f34876f = true;
                    }
                } else if (index == R.styleable.f34699ma) {
                    this.f34874d = typedArrayObtainStyledAttributes.getDimension(index, this.f34874d);
                } else if (index == R.styleable.f34711na) {
                    this.f34872b = typedArrayObtainStyledAttributes.getDimension(index, this.f34872b);
                } else if (index == R.styleable.f34723oa) {
                    this.f34873c = typedArrayObtainStyledAttributes.getDimension(index, this.f34873c);
                } else if (index == R.styleable.f34735pa) {
                    this.f34871a = typedArrayObtainStyledAttributes.getDimension(index, this.f34871a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        boolean m26221a(float f3, float f4) {
            if (!Float.isNaN(this.f34871a) && f3 < this.f34871a) {
                return false;
            }
            if (!Float.isNaN(this.f34872b) && f4 < this.f34872b) {
                return false;
            }
            if (Float.isNaN(this.f34873c) || f3 <= this.f34873c) {
                return Float.isNaN(this.f34874d) || f4 <= this.f34874d;
            }
            return false;
        }
    }

    public StateSet(Context context, XmlPullParser xmlPullParser) {
        m26215b(context, xmlPullParser);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    private void m26215b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34317F9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == R.styleable.f34329G9) {
                this.f34861a = typedArrayObtainStyledAttributes.getResourceId(index, this.f34861a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            State state = null;
            while (true) {
                byte b3 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b3 = 2;
                            } else {
                                b3 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b3 = 0;
                            } else {
                                b3 = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b3 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b3 = 3;
                            } else {
                                b3 = -1;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 2) {
                        state = new State(context, xmlPullParser);
                        this.f34864d.put(state.f34867a, state);
                    } else if (b3 == 3) {
                        Variant variant = new Variant(context, xmlPullParser);
                        if (state != null) {
                            state.m26219a(variant);
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m26216a(int i3, int i4, float f3, float f4) {
        State state = (State) this.f34864d.get(i4);
        if (state == null) {
            return i4;
        }
        if (f3 == -1.0f || f4 == -1.0f) {
            if (state.f34869c == i3) {
                return i3;
            }
            Iterator it = state.f34868b.iterator();
            while (it.hasNext()) {
                if (i3 == ((Variant) it.next()).f34875e) {
                    return i3;
                }
            }
            return state.f34869c;
        }
        Variant variant = null;
        for (Variant variant2 : state.f34868b) {
            if (variant2.m26221a(f3, f4)) {
                if (i3 == variant2.f34875e) {
                    return i3;
                }
                variant = variant2;
            }
        }
        return variant != null ? variant.f34875e : state.f34869c;
    }

    /* JADX INFO: renamed from: c */
    public int m26217c(int i3, int i4, int i5) {
        return m26218d(-1, i3, i4, i5);
    }

    /* JADX INFO: renamed from: d */
    public int m26218d(int i3, int i4, float f3, float f4) {
        int iM26220b;
        if (i3 != i4) {
            State state = (State) this.f34864d.get(i4);
            if (state == null) {
                return -1;
            }
            int iM26220b2 = state.m26220b(f3, f4);
            return iM26220b2 == -1 ? state.f34869c : ((Variant) state.f34868b.get(iM26220b2)).f34875e;
        }
        State state2 = i4 == -1 ? (State) this.f34864d.valueAt(0) : (State) this.f34864d.get(this.f34862b);
        if (state2 == null) {
            return -1;
        }
        if ((this.f34863c == -1 || !((Variant) state2.f34868b.get(i3)).m26221a(f3, f4)) && i3 != (iM26220b = state2.m26220b(f3, f4))) {
            return iM26220b == -1 ? state2.f34869c : ((Variant) state2.f34868b.get(iM26220b)).f34875e;
        }
        return i3;
    }
}
