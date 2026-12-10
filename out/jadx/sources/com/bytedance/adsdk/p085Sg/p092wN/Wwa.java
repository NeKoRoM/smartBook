package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class Wwa implements InterfaceC5795zG<Integer> {
    public static final Wwa YFl = new Wwa();

    private Wwa() {
    }

    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public Integer mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        return Integer.valueOf(Math.round(C5790qO.m56440Sg(jsonReader) * f3));
    }
}
