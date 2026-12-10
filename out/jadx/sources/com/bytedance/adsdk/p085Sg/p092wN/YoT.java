package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class YoT implements InterfaceC5795zG<Float> {
    public static final YoT YFl = new YoT();

    private YoT() {
    }

    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public Float mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        return Float.valueOf(C5790qO.m56440Sg(jsonReader) * f3);
    }
}
