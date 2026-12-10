package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.p088tN.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.GS */
/* JADX INFO: loaded from: classes7.dex */
public class C5775GS implements InterfaceC5795zG<pDU> {
    public static final C5775GS YFl = new C5775GS();

    private C5775GS() {
    }

    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public pDU mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listYFl = null;
        List<PointF> listYFl2 = null;
        List<PointF> listYFl3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listYFl2 = C5790qO.YFl(jsonReader, f3);
                    break;
                case "o":
                    listYFl3 = C5790qO.YFl(jsonReader, f3);
                    break;
                case "v":
                    listYFl = C5790qO.YFl(jsonReader, f3);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listYFl == null || listYFl2 == null || listYFl3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listYFl.isEmpty()) {
            return new pDU(new PointF(), false, Collections.emptyList());
        }
        int size = listYFl.size();
        PointF pointF = listYFl.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 1; i3 < size; i3++) {
            PointF pointF2 = listYFl.get(i3);
            int i4 = i3 - 1;
            arrayList.add(new YFl(C5771wN.YFl(listYFl.get(i4), listYFl3.get(i4)), C5771wN.YFl(pointF2, listYFl2.get(i3)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listYFl.get(0);
            int i5 = size - 1;
            arrayList.add(new YFl(C5771wN.YFl(listYFl.get(i5), listYFl3.get(i5)), C5771wN.YFl(pointF3, listYFl2.get(0)), pointF3));
        }
        return new pDU(pointF, zNextBoolean, arrayList);
    }
}
