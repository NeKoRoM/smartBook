package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {

    /* JADX INFO: renamed from: a */
    public static final ShapeDataParser f51725a = new ShapeDataParser();

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51726b = JsonReader.Options.m44259a("c", "v", "i", "o");

    private ShapeDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ShapeData mo44176a(JsonReader jsonReader, float f3) {
        if (jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo44243b();
        }
        jsonReader.mo44244c();
        List listM44203f = null;
        List listM44203f2 = null;
        List listM44203f3 = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51726b);
            if (iMo44255q == 0) {
                zMo44248h = jsonReader.mo44248h();
            } else if (iMo44255q == 1) {
                listM44203f = JsonUtils.m44203f(jsonReader, f3);
            } else if (iMo44255q == 2) {
                listM44203f2 = JsonUtils.m44203f(jsonReader, f3);
            } else if (iMo44255q != 3) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                listM44203f3 = JsonUtils.m44203f(jsonReader, f3);
            }
        }
        jsonReader.mo44246e();
        if (jsonReader.mo44253n() == JsonReader.Token.END_ARRAY) {
            jsonReader.mo44245d();
        }
        if (listM44203f == null || listM44203f2 == null || listM44203f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM44203f.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
        }
        int size = listM44203f.size();
        PointF pointF = (PointF) listM44203f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 1; i3 < size; i3++) {
            PointF pointF2 = (PointF) listM44203f.get(i3);
            int i4 = i3 - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m44335a((PointF) listM44203f.get(i4), (PointF) listM44203f3.get(i4)), MiscUtils.m44335a(pointF2, (PointF) listM44203f2.get(i3)), pointF2));
        }
        if (zMo44248h) {
            PointF pointF3 = (PointF) listM44203f.get(0);
            int i5 = size - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m44335a((PointF) listM44203f.get(i5), (PointF) listM44203f3.get(i5)), MiscUtils.m44335a(pointF3, (PointF) listM44203f2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zMo44248h, arrayList);
    }
}
