package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.p085Sg.p088tN.C5735Sg;
import io.appmetrica.analytics.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class NjR implements InterfaceC5795zG<C5735Sg> {
    public static final NjR YFl = new NjR();

    private NjR() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public C5735Sg mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        C5735Sg.YFl yFl = C5735Sg.YFl.CENTER;
        jsonReader.beginObject();
        C5735Sg.YFl yFl2 = yFl;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        int iNextInt = 0;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iYFl = 0;
        int iYFl2 = 0;
        float fNextDouble4 = 0.0f;
        boolean zNextBoolean = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case 102:
                    if (strNextName.equals("f")) {
                        b3 = 0;
                    }
                    break;
                case 106:
                    if (strNextName.equals("j")) {
                        b3 = 1;
                    }
                    break;
                case BuildConfig.API_LEVEL /* 115 */:
                    if (strNextName.equals("s")) {
                        b3 = 2;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b3 = 3;
                    }
                    break;
                case 3261:
                    if (strNextName.equals("fc")) {
                        b3 = 4;
                    }
                    break;
                case 3452:
                    if (strNextName.equals("lh")) {
                        b3 = 5;
                    }
                    break;
                case 3463:
                    if (strNextName.equals("ls")) {
                        b3 = 6;
                    }
                    break;
                case 3543:
                    if (strNextName.equals("of")) {
                        b3 = 7;
                    }
                    break;
                case 3587:
                    if (strNextName.equals("ps")) {
                        b3 = 8;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        b3 = 9;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        b3 = 10;
                    }
                    break;
                case 3687:
                    if (strNextName.equals("sz")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 3710:
                    if (strNextName.equals("tr")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 1:
                    int iNextInt2 = jsonReader.nextInt();
                    yFl2 = C5735Sg.YFl.CENTER;
                    if (iNextInt2 <= yFl2.ordinal() && iNextInt2 >= 0) {
                        yFl2 = C5735Sg.YFl.values()[iNextInt2];
                    }
                    break;
                case 2:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 3:
                    strNextString = jsonReader.nextString();
                    break;
                case 4:
                    iYFl = C5790qO.YFl(jsonReader);
                    break;
                case 5:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    jsonReader.beginArray();
                    PointF pointF3 = new PointF(((float) jsonReader.nextDouble()) * f3, ((float) jsonReader.nextDouble()) * f3);
                    jsonReader.endArray();
                    pointF = pointF3;
                    break;
                case 9:
                    iYFl2 = C5790qO.YFl(jsonReader);
                    break;
                case 10:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case 11:
                    jsonReader.beginArray();
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f3, ((float) jsonReader.nextDouble()) * f3);
                    jsonReader.endArray();
                    pointF2 = pointF4;
                    break;
                case 12:
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C5735Sg(strNextString, strNextString2, fNextDouble, yFl2, iNextInt, fNextDouble2, fNextDouble3, iYFl, iYFl2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }
}
