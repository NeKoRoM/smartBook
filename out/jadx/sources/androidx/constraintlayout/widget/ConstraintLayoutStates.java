package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
public class ConstraintLayoutStates {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f34075a;

    /* JADX INFO: renamed from: b */
    ConstraintSet f34076b;

    /* JADX INFO: renamed from: c */
    int f34077c = -1;

    /* JADX INFO: renamed from: d */
    int f34078d = -1;

    /* JADX INFO: renamed from: e */
    private SparseArray f34079e = new SparseArray();

    /* JADX INFO: renamed from: f */
    private SparseArray f34080f = new SparseArray();

    /* JADX INFO: renamed from: g */
    private ConstraintsChangedListener f34081g = null;

    static class State {

        /* JADX INFO: renamed from: a */
        int f34082a;

        /* JADX INFO: renamed from: b */
        ArrayList f34083b = new ArrayList();

        /* JADX INFO: renamed from: c */
        int f34084c;

        /* JADX INFO: renamed from: d */
        ConstraintSet f34085d;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.f34084c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34257A9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34269B9) {
                    this.f34082a = typedArrayObtainStyledAttributes.getResourceId(index, this.f34082a);
                } else if (index == R.styleable.f34281C9) {
                    this.f34084c = typedArrayObtainStyledAttributes.getResourceId(index, this.f34084c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f34084c);
                    context.getResources().getResourceName(this.f34084c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.f34085d = constraintSet;
                        constraintSet.m26176o(context, this.f34084c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        void m26134a(Variant variant) {
            this.f34083b.add(variant);
        }

        /* JADX INFO: renamed from: b */
        public int m26135b(float f3, float f4) {
            for (int i3 = 0; i3 < this.f34083b.size(); i3++) {
                if (((Variant) this.f34083b.get(i3)).m26136a(f3, f4)) {
                    return i3;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Variant {

        /* JADX INFO: renamed from: a */
        float f34086a;

        /* JADX INFO: renamed from: b */
        float f34087b;

        /* JADX INFO: renamed from: c */
        float f34088c;

        /* JADX INFO: renamed from: d */
        float f34089d;

        /* JADX INFO: renamed from: e */
        int f34090e;

        /* JADX INFO: renamed from: f */
        ConstraintSet f34091f;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.f34086a = Float.NaN;
            this.f34087b = Float.NaN;
            this.f34088c = Float.NaN;
            this.f34089d = Float.NaN;
            this.f34090e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34675ka);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34687la) {
                    this.f34090e = typedArrayObtainStyledAttributes.getResourceId(index, this.f34090e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f34090e);
                    context.getResources().getResourceName(this.f34090e);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.f34091f = constraintSet;
                        constraintSet.m26176o(context, this.f34090e);
                    }
                } else if (index == R.styleable.f34699ma) {
                    this.f34089d = typedArrayObtainStyledAttributes.getDimension(index, this.f34089d);
                } else if (index == R.styleable.f34711na) {
                    this.f34087b = typedArrayObtainStyledAttributes.getDimension(index, this.f34087b);
                } else if (index == R.styleable.f34723oa) {
                    this.f34088c = typedArrayObtainStyledAttributes.getDimension(index, this.f34088c);
                } else if (index == R.styleable.f34735pa) {
                    this.f34086a = typedArrayObtainStyledAttributes.getDimension(index, this.f34086a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        boolean m26136a(float f3, float f4) {
            if (!Float.isNaN(this.f34086a) && f3 < this.f34086a) {
                return false;
            }
            if (!Float.isNaN(this.f34087b) && f4 < this.f34087b) {
                return false;
            }
            if (Float.isNaN(this.f34088c) || f3 <= this.f34088c) {
                return Float.isNaN(this.f34089d) || f4 <= this.f34089d;
            }
            return false;
        }
    }

    ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i3) {
        this.f34075a = constraintLayout;
        m26130a(context, i3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private void m26130a(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            int eventType = xml.getEventType();
            State state = null;
            while (true) {
                byte b3 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b3 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 2) {
                        state = new State(context, xml);
                        this.f34079e.put(state.f34082a, state);
                    } else if (b3 == 3) {
                        Variant variant = new Variant(context, xml);
                        if (state != null) {
                            state.m26134a(variant);
                        }
                    } else if (b3 == 4) {
                        m26131b(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m26131b(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                constraintSet.m26164G(context, xmlPullParser);
                this.f34080f.put(identifier, constraintSet);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m26132c(ConstraintsChangedListener constraintsChangedListener) {
        this.f34081g = constraintsChangedListener;
    }

    /* JADX INFO: renamed from: d */
    public void m26133d(int i3, float f3, float f4) {
        int iM26135b;
        int i4 = this.f34077c;
        if (i4 == i3) {
            State state = i3 == -1 ? (State) this.f34079e.valueAt(0) : (State) this.f34079e.get(i4);
            int i5 = this.f34078d;
            if ((i5 == -1 || !((Variant) state.f34083b.get(i5)).m26136a(f3, f4)) && this.f34078d != (iM26135b = state.m26135b(f3, f4))) {
                ConstraintSet constraintSet = iM26135b == -1 ? this.f34076b : ((Variant) state.f34083b.get(iM26135b)).f34091f;
                int i6 = iM26135b == -1 ? state.f34084c : ((Variant) state.f34083b.get(iM26135b)).f34090e;
                if (constraintSet == null) {
                    return;
                }
                this.f34078d = iM26135b;
                ConstraintsChangedListener constraintsChangedListener = this.f34081g;
                if (constraintsChangedListener != null) {
                    constraintsChangedListener.m26210b(-1, i6);
                }
                constraintSet.m26171i(this.f34075a);
                ConstraintsChangedListener constraintsChangedListener2 = this.f34081g;
                if (constraintsChangedListener2 != null) {
                    constraintsChangedListener2.m26209a(-1, i6);
                    return;
                }
                return;
            }
            return;
        }
        this.f34077c = i3;
        State state2 = (State) this.f34079e.get(i3);
        int iM26135b2 = state2.m26135b(f3, f4);
        ConstraintSet constraintSet2 = iM26135b2 == -1 ? state2.f34085d : ((Variant) state2.f34083b.get(iM26135b2)).f34091f;
        int i7 = iM26135b2 == -1 ? state2.f34084c : ((Variant) state2.f34083b.get(iM26135b2)).f34090e;
        if (constraintSet2 == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i3 + ", dim =" + f3 + ", " + f4);
            return;
        }
        this.f34078d = iM26135b2;
        ConstraintsChangedListener constraintsChangedListener3 = this.f34081g;
        if (constraintsChangedListener3 != null) {
            constraintsChangedListener3.m26210b(i3, i7);
        }
        constraintSet2.m26171i(this.f34075a);
        ConstraintsChangedListener constraintsChangedListener4 = this.f34081g;
        if (constraintsChangedListener4 != null) {
            constraintsChangedListener4.m26209a(i3, i7);
        }
    }
}
