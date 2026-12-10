package com.bytedance.sdk.openadsdk.AlY;

import com.kursx.smartbook.p211db.model.Word;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.vc */
/* JADX INFO: loaded from: classes8.dex */
public class C6248vc extends YFl {

    /* JADX INFO: renamed from: tN */
    public static final SimpleDateFormat f65149tN = new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS, Locale.US);

    public C6248vc(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.YFl
    /* JADX INFO: renamed from: tN */
    public JSONObject mo57846tN() {
        return this.f64949Sg;
    }
}
