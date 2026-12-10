package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.demandOnly.InterfaceC13765p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.o4 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/o4;", "", "", "instanceId", "Lcom/ironsource/mediationsdk/demandOnly/p;", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13862o4 {

    /* JADX INFO: renamed from: com.ironsource.o4$a */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/o4$a;", "Lcom/ironsource/o4;", "", "instanceId", "Lcom/ironsource/mediationsdk/demandOnly/p;", "a", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", C13748d.f101437j, "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13862o4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final JSONObject instances;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(@Nullable JSONObject jSONObject) {
            this.instances = jSONObject;
        }

        public /* synthetic */ a(JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? new JSONObject() : jSONObject);
        }

        @Override // com.json.InterfaceC13862o4
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC13765p mo97191a(@NotNull String instanceId) {
            Intrinsics.m151744j(instanceId, "instanceId");
            JSONObject jSONObject = this.instances;
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(instanceId) : null;
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("plumbus") : null;
            return strOptString != null ? new InterfaceC13765p.a(strOptString) : new InterfaceC13765p.b();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    InterfaceC13765p mo97191a(@NotNull String instanceId);
}
