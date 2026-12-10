package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22695wh f149818a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m42<v51> f149819b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final d32 f149820c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final c82 f149821d;

    public /* synthetic */ a72(Context context, hj1 hj1Var) {
        this(context, hj1Var, new C22695wh(), new m42(context, new w51()), new d32(context, hj1Var), new c82());
    }

    @JvmOverloads
    public a72(@NotNull Context context, @NotNull hj1 reporter, @NotNull C22695wh base64Parser, @NotNull m42<v51> videoAdInfoListCreator, @NotNull d32 vastXmlParser, @NotNull c82 videoSettingsParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(base64Parser, "base64Parser");
        Intrinsics.m151744j(videoAdInfoListCreator, "videoAdInfoListCreator");
        Intrinsics.m151744j(vastXmlParser, "vastXmlParser");
        Intrinsics.m151744j(videoSettingsParser, "videoSettingsParser");
        this.f149818a = base64Parser;
        this.f149819b = videoAdInfoListCreator;
        this.f149820c = vastXmlParser;
        this.f149821d = videoSettingsParser;
    }

    /* JADX INFO: renamed from: a */
    public final Object m133853a(JSONObject jsonValue) throws n11 {
        h22 h22VarM135220a;
        Object objM150685b;
        Intrinsics.m151744j(jsonValue, "jsonValue");
        b82 b82Var = null;
        try {
            h22VarM135220a = this.f149820c.m135220a(this.f149818a.m142434a("vast", jsonValue));
        } catch (Exception unused) {
            h22VarM135220a = null;
        }
        if (h22VarM135220a == null || h22VarM135220a.m136880b().isEmpty()) {
            throw new n11("Invalid VAST in response");
        }
        ArrayList arrayListM138804a = this.f149819b.m138804a(h22VarM135220a.m136880b());
        if (arrayListM138804a.isEmpty()) {
            throw new n11("Invalid VAST in response");
        }
        JSONObject settingsJson = jsonValue.optJSONObject("settings");
        if (settingsJson != null) {
            this.f149821d.getClass();
            Intrinsics.m151744j(settingsJson, "settingsJson");
            boolean zOptBoolean = settingsJson.optBoolean("volumeControlVisible", true);
            boolean zOptBoolean2 = settingsJson.optBoolean("isProgressBarHidden", false);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(Double.valueOf(settingsJson.getDouble("initialVolume")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            b82Var = new b82(zOptBoolean, zOptBoolean2, (Double) (Result.m150690g(objM150685b) ? null : objM150685b));
        }
        return new u32(arrayListM138804a, b82Var);
    }
}
