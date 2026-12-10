package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.rkt;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.mB */
/* JADX INFO: loaded from: classes12.dex */
class C5786mB {
    static rkt YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        InterfaceC5745tN interfaceC5745tNYFl = qsH.YFl(jsonReader, dsw);
                        if (interfaceC5745tNYFl != null) {
                            arrayList.add(interfaceC5745tNYFl);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new rkt(strNextString, arrayList, zNextBoolean);
    }
}
