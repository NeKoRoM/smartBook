package com.json;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.gl, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0003B!\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/gl;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/json/JSONObject;", "c", InterfaceC14040f.b.f103168c, InterfaceC14040f.b.f103172g, "params", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "e", "Lorg/json/JSONObject;", "f", "()Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class MessageToNative {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String adId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String command;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final JSONObject params;

    /* JADX INFO: renamed from: com.ironsource.gl$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/gl$a;", "", "", "jsonStr", "Lcom/ironsource/gl;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final MessageToNative m94927a(@NotNull String jsonStr) throws JSONException {
            Intrinsics.m151744j(jsonStr, "jsonStr");
            JSONObject jSONObject = new JSONObject(jsonStr);
            String adId = jSONObject.getString(InterfaceC14040f.b.f103168c);
            String command = jSONObject.getString(InterfaceC14040f.b.f103172g);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            Intrinsics.m151743i(adId, "adId");
            Intrinsics.m151743i(command, "command");
            return new MessageToNative(adId, command, jSONObjectOptJSONObject);
        }
    }

    public MessageToNative(@NotNull String adId, @NotNull String command, @Nullable JSONObject jSONObject) {
        Intrinsics.m151744j(adId, "adId");
        Intrinsics.m151744j(command, "command");
        this.adId = adId;
        this.command = command;
        this.params = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ MessageToNative m94918a(MessageToNative messageToNative, String str, String str2, JSONObject jSONObject, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = messageToNative.adId;
        }
        if ((i3 & 2) != 0) {
            str2 = messageToNative.command;
        }
        if ((i3 & 4) != 0) {
            jSONObject = messageToNative.params;
        }
        return messageToNative.m94920a(str, str2, jSONObject);
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final MessageToNative m94919a(@NotNull String str) throws JSONException {
        return INSTANCE.m94927a(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final MessageToNative m94920a(@NotNull String adId, @NotNull String command, @Nullable JSONObject params) {
        Intrinsics.m151744j(adId, "adId");
        Intrinsics.m151744j(command, "command");
        return new MessageToNative(adId, command, params);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final JSONObject getParams() {
        return this.params;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m94924d() {
        return this.adId;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m94925e() {
        return this.command;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageToNative)) {
            return false;
        }
        MessageToNative messageToNative = (MessageToNative) other;
        return Intrinsics.m151739e(this.adId, messageToNative.adId) && Intrinsics.m151739e(this.command, messageToNative.command) && Intrinsics.m151739e(this.params, messageToNative.params);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final JSONObject m94926f() {
        return this.params;
    }

    public int hashCode() {
        int iHashCode = ((this.adId.hashCode() * 31) + this.command.hashCode()) * 31;
        JSONObject jSONObject = this.params;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessageToNative(adId=" + this.adId + ", command=" + this.command + ", params=" + this.params + ')';
    }
}
