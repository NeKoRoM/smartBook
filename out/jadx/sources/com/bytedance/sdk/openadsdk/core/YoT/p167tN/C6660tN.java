package com.bytedance.sdk.openadsdk.core.YoT.p167tN;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.tN.tN */
/* JADX INFO: loaded from: classes8.dex */
public class C6660tN {

    /* JADX INFO: renamed from: Sg */
    @NonNull
    private final Map<EnumC6656Sg, String> f66411Sg;

    @NonNull
    private final List<String> YFl;

    public C6660tN(@NonNull List<String> list) {
        this.YFl = list;
        HashMap map = new HashMap();
        this.f66411Sg = map;
        map.put(EnumC6656Sg.CACHEBUSTING, m59037Sg());
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    private String m59037Sg() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    private String m59038Sg(long j3) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j3)), Long.valueOf(timeUnit.toMinutes(j3) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j3) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j3 % 1000));
    }

    @NonNull
    public C6660tN YFl(@Nullable long j3) {
        if (j3 >= 0) {
            String strM59038Sg = m59038Sg(j3);
            if (!TextUtils.isEmpty(strM59038Sg)) {
                this.f66411Sg.put(EnumC6656Sg.CONTENTPLAYHEAD, strM59038Sg);
            }
        }
        return this;
    }

    @NonNull
    public C6660tN YFl(@Nullable YFl yFl) {
        if (yFl != null) {
            this.f66411Sg.put(EnumC6656Sg.ERRORCODE, yFl.YFl());
        }
        return this;
    }

    @NonNull
    public C6660tN YFl(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, C16907C.UTF8_NAME);
            } catch (Throwable unused) {
            }
            this.f66411Sg.put(EnumC6656Sg.ASSETURI, str);
        }
        return this;
    }

    @NonNull
    public List<String> YFl() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.YFl) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (EnumC6656Sg enumC6656Sg : EnumC6656Sg.values()) {
                    String str = this.f66411Sg.get(enumC6656Sg);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = strReplaceAll.replaceAll("\\[" + enumC6656Sg.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }
}
