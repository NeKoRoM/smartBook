package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.NjR;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.YI */
/* JADX INFO: loaded from: classes2.dex */
class C5779YI {
    static NjR YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        return new NjR(dsw, aIu.YFl(jsonReader, dsw, C5770vc.YFl(), dXO.YFl, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
