package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.Log;
import com.json.C14170v8;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
final class zzvs {
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    public static Map zza(Context context, int i3) {
        byte b3;
        HashMap map = new HashMap();
        try {
            Resources resources = context.getResources();
            if (resources == null) {
                Log.e("DefaultsXmlParser", "Could not find the resources of the current context while trying to set defaults from an XML.");
            } else {
                XmlResourceParser xml = resources.getXml(i3);
                String name = null;
                String text = null;
                String text2 = null;
                for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                    if (eventType == 2) {
                        name = xml.getName();
                    } else if (eventType == 3) {
                        if (xml.getName().equals("entry")) {
                            if (text == null || text2 == null) {
                                Log.w("DefaultsXmlParser", "An entry in the defaults XML has an invalid key and/or value tag.");
                            } else {
                                map.put(text, text2);
                            }
                            text = null;
                            text2 = null;
                        }
                        name = null;
                    } else if (eventType == 4 && name != null) {
                        int iHashCode = name.hashCode();
                        if (iHashCode != 106079) {
                            if (iHashCode == 111972721 && name.equals("value")) {
                                b3 = 1;
                            } else {
                                b3 = -1;
                            }
                        } else if (name.equals(C14170v8.h.f104159W)) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                        if (b3 == 0) {
                            text = xml.getText();
                        } else if (b3 != 1) {
                            Log.w("DefaultsXmlParser", "Encountered an unexpected tag while parsing the defaults XML.");
                        } else {
                            text2 = xml.getText();
                        }
                    }
                }
            }
        } catch (IOException e3) {
            e = e3;
            Log.e("DefaultsXmlParser", "Encountered an error while parsing the defaults XML file.", e);
        } catch (XmlPullParserException e4) {
            e = e4;
            Log.e("DefaultsXmlParser", "Encountered an error while parsing the defaults XML file.", e);
        }
        return map;
    }
}
