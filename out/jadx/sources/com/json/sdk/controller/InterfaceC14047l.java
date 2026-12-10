package com.json.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.json.C13546ha;
import com.json.C13947qf;
import com.json.InterfaceC13830n9;
import com.json.InterfaceC13867o9;
import com.json.InterfaceC13904p9;
import com.json.MessageToNative;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.l */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC14047l {

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.l$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo94145a(@NotNull InterfaceC14040f.CallbackToNative callbackToNative);
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.l$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo93606a(@NotNull MessageToNative messageToNative);
    }

    /* JADX INFO: renamed from: a */
    void mo97940a();

    /* JADX INFO: renamed from: a */
    void mo97941a(Activity activity);

    /* JADX INFO: renamed from: a */
    void mo97942a(Context context);

    /* JADX INFO: renamed from: a */
    void mo97943a(C13546ha c13546ha);

    /* JADX INFO: renamed from: a */
    void mo97944a(C13546ha c13546ha, Map<String, String> map, InterfaceC13830n9 interfaceC13830n9);

    /* JADX INFO: renamed from: a */
    void mo97945a(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9);

    /* JADX INFO: renamed from: a */
    void mo97946a(InterfaceC14040f.MessageToController messageToController, @Nullable a aVar);

    /* JADX INFO: renamed from: a */
    void mo97948a(String str, InterfaceC13867o9 interfaceC13867o9);

    /* JADX INFO: renamed from: a */
    void mo97950a(String str, String str2, C13546ha c13546ha, InterfaceC13830n9 interfaceC13830n9);

    /* JADX INFO: renamed from: a */
    void mo97951a(String str, String str2, C13546ha c13546ha, InterfaceC13867o9 interfaceC13867o9);

    /* JADX INFO: renamed from: a */
    void mo97952a(String str, String str2, C13546ha c13546ha, InterfaceC13904p9 interfaceC13904p9);

    /* JADX INFO: renamed from: a */
    void mo97953a(JSONObject jSONObject);

    /* JADX INFO: renamed from: a */
    void mo97954a(JSONObject jSONObject, InterfaceC13830n9 interfaceC13830n9);

    /* JADX INFO: renamed from: a */
    void mo97955a(JSONObject jSONObject, InterfaceC13867o9 interfaceC13867o9);

    /* JADX INFO: renamed from: a */
    void mo97956a(JSONObject jSONObject, InterfaceC13904p9 interfaceC13904p9);

    /* JADX INFO: renamed from: a */
    boolean mo97957a(String str);

    /* JADX INFO: renamed from: b */
    void mo97958b(Context context);

    /* JADX INFO: renamed from: b */
    void mo97959b(C13546ha c13546ha);

    /* JADX INFO: renamed from: b */
    void mo97960b(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9);

    /* JADX INFO: renamed from: b */
    void mo97961b(JSONObject jSONObject);

    /* JADX INFO: renamed from: d */
    void mo97962d();

    void destroy();

    @Deprecated
    /* JADX INFO: renamed from: e */
    void mo97963e();

    /* JADX INFO: renamed from: f */
    void mo97964f();

    /* JADX INFO: renamed from: g */
    C13947qf.c mo97965g();
}
