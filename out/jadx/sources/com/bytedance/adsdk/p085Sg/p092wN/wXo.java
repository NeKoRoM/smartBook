package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.NjR;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
class wXo {
    static <T> List<YFl<T>> YFl(JsonReader jsonReader, DSW dsw, float f3, InterfaceC5795zG<T> interfaceC5795zG, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            dsw.YFl("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(aIu.YFl(jsonReader, dsw, f3, interfaceC5795zG, false, z2));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(aIu.YFl(jsonReader, dsw, f3, interfaceC5795zG, true, z2));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(aIu.YFl(jsonReader, dsw, f3, interfaceC5795zG, false, z2));
            }
        }
        jsonReader.endObject();
        YFl(arrayList);
        return arrayList;
    }

    public static <T> void YFl(List<? extends YFl<T>> list) {
        int i3;
        T t2;
        int size = list.size();
        int i4 = 0;
        while (true) {
            i3 = size - 1;
            if (i4 >= i3) {
                break;
            }
            YFl<T> yFl = list.get(i4);
            i4++;
            YFl<T> yFl2 = list.get(i4);
            yFl.DSW = Float.valueOf(yFl2.f62975vc);
            if (yFl.f62971Sg == null && (t2 = yFl2.YFl) != null) {
                yFl.f62971Sg = t2;
                if (yFl instanceof NjR) {
                    ((NjR) yFl).YFl();
                }
            }
        }
        YFl<T> yFl3 = list.get(i3);
        if ((yFl3.YFl == null || yFl3.f62971Sg == null) && list.size() > 1) {
            list.remove(yFl3);
        }
    }
}
