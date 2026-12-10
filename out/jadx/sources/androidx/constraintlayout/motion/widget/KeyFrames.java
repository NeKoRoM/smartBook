package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes13.dex */
public class KeyFrames {

    /* JADX INFO: renamed from: b */
    static HashMap f33441b;

    /* JADX INFO: renamed from: a */
    private HashMap f33442a = new HashMap();

    static {
        HashMap map = new HashMap();
        f33441b = map;
        try {
            map.put("KeyAttribute", KeyAttributes.class.getConstructor(null));
            f33441b.put("KeyPosition", KeyPosition.class.getConstructor(null));
            f33441b.put("KeyCycle", KeyCycle.class.getConstructor(null));
            f33441b.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(null));
            f33441b.put("KeyTrigger", KeyTrigger.class.getConstructor(null));
        } catch (NoSuchMethodException e3) {
            Log.e("KeyFrames", "unable to load", e3);
        }
    }

    public KeyFrames() {
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) {
        Exception e3;
        Key key;
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlPullParser.getEventType();
            Key key2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f33441b.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) f33441b.get(name);
                            if (constructor == null) {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                            key = (Key) constructor.newInstance(null);
                            try {
                                key.mo25610e(context, Xml.asAttributeSet(xmlPullParser));
                                m25695c(key);
                            } catch (Exception e4) {
                                e3 = e4;
                                Log.e("KeyFrames", "unable to create ", e3);
                            }
                            key2 = key;
                        } catch (Exception e5) {
                            Key key3 = key2;
                            e3 = e5;
                            key = key3;
                        }
                        Log.e("KeyFrames", "unable to create ", e3);
                        key2 = key;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (key2 != null && (map2 = key2.f33401e) != null) {
                            ConstraintAttribute.m26096i(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && key2 != null && (map = key2.f33401e) != null) {
                        ConstraintAttribute.m26096i(context, xmlPullParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25693a(MotionController motionController) {
        ArrayList arrayList = (ArrayList) this.f33442a.get(-1);
        if (arrayList != null) {
            motionController.m25780b(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25694b(MotionController motionController) {
        ArrayList arrayList = (ArrayList) this.f33442a.get(Integer.valueOf(motionController.f33542c));
        if (arrayList != null) {
            motionController.m25780b(arrayList);
        }
        ArrayList<Key> arrayList2 = (ArrayList) this.f33442a.get(-1);
        if (arrayList2 != null) {
            for (Key key : arrayList2) {
                if (key.m25611f(((ConstraintLayout.LayoutParams) motionController.f33541b.getLayoutParams()).f34022c0)) {
                    motionController.m25779a(key);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25695c(Key key) {
        if (!this.f33442a.containsKey(Integer.valueOf(key.f33398b))) {
            this.f33442a.put(Integer.valueOf(key.f33398b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.f33442a.get(Integer.valueOf(key.f33398b));
        if (arrayList != null) {
            arrayList.add(key);
        }
    }

    /* JADX INFO: renamed from: d */
    public ArrayList m25696d(int i3) {
        return (ArrayList) this.f33442a.get(Integer.valueOf(i3));
    }
}
