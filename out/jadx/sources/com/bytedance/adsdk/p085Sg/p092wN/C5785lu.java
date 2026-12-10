package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Path;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5736EH;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.lu */
/* JADX INFO: loaded from: classes8.dex */
class C5785lu {
    static C5736EH YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        AlY alY = null;
        String strNextString = null;
        YFl yFlDSW = null;
        int iNextInt = 1;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    yFlDSW = AlY.DSW(jsonReader, dsw);
                    break;
                case "o":
                    alY = AlY.m56426Sg(jsonReader, dsw);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (alY == null) {
            alY = new AlY(Collections.singletonList(new com.bytedance.adsdk.p085Sg.DSW.YFl(100)));
        }
        return new C5736EH(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, yFlDSW, alY, zNextBoolean2);
    }
}
