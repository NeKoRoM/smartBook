package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.v */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0006\u0010\u0007\u001a\u00020\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/v;", "Lcom/ironsource/wr;", "Lorg/json/JSONObject;", "Lcom/ironsource/ur;", "Lcom/ironsource/t;", "historyEvent", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "record", "a", "Lcom/ironsource/vr;", C14170v8.a.f104004s, "", "", "", "Lcom/ironsource/a2;", "Ljava/util/Map;", "adUnitsHistory", "", "I", "_currentlyLoadedAds", "()I", "currentlyLoadedAds", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14161v implements InterfaceC14226wr<JSONObject>, InterfaceC14152ur<C14087t> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C12907a2> adUnitsHistory = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int _currentlyLoadedAds;

    /* JADX INFO: renamed from: com.ironsource.v$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103944a;

        static {
            int[] iArr = new int[EnumC14115tr.values().length];
            try {
                iArr[EnumC14115tr.LoadRequest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC14115tr.LoadSuccess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC14115tr.ShowSuccess.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC14115tr.ShowFailed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC14115tr.Destroyed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f103944a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m98597b(C14087t historyEvent) {
        int i3;
        int i4;
        int i5 = a.f103944a[historyEvent.getRecordType().ordinal()];
        if (i5 == 2) {
            i3 = this._currentlyLoadedAds + 1;
        } else if ((i5 != 3 && i5 != 4 && i5 != 5) || (i4 = this._currentlyLoadedAds) <= 0) {
            return;
        } else {
            i3 = i4 - 1;
        }
        this._currentlyLoadedAds = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int get_currentlyLoadedAds() {
        return this._currentlyLoadedAds;
    }

    @Override // com.json.InterfaceC14152ur
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo90659a(@NotNull C14087t record) {
        Intrinsics.m151744j(record, "record");
        String adUnitId = record.getAdUnitId();
        Map<String, C12907a2> map = this.adUnitsHistory;
        C12907a2 c12907a2 = map.get(adUnitId);
        if (c12907a2 == null) {
            c12907a2 = new C12907a2();
            map.put(adUnitId, c12907a2);
        }
        c12907a2.mo90659a(record.m98308a(new C14124u()));
        m98597b(record);
    }

    @Override // com.json.InterfaceC13871od
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo90658a(@NotNull EnumC14189vr mode) throws JSONException {
        Intrinsics.m151744j(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C12907a2> entry : this.adUnitsHistory.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObjectMo90658a = entry.getValue().mo90658a(mode);
            if (jSONObjectMo90658a.length() > 0) {
                jSONObject.put(key, jSONObjectMo90658a);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m98600b() {
        return !this.adUnitsHistory.isEmpty();
    }
}
