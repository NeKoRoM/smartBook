package com.json;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.lb */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B3\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000106\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0007\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001J\u000e\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010'\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u0010\u0010&R\u0017\u0010,\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u0007\u0010+R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b)\u00100¨\u0006;"}, m150671d2 = {"Lcom/ironsource/lb;", "Lcom/ironsource/w1;", "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "", "a", "eventInterface", "", "", "isPublisherLoad", "Lcom/ironsource/x1;", "Lcom/ironsource/x1;", "wrapper", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "()Ljava/util/List;", "eventsInterfaces", "Lcom/ironsource/ug;", "Lcom/ironsource/ug;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/ug;", C14170v8.a.f103990e, "Lcom/ironsource/sk;", "Lcom/ironsource/sk;", "e", "()Lcom/ironsource/sk;", "load", "Lcom/ironsource/pt;", "Lcom/ironsource/pt;", "f", "()Lcom/ironsource/pt;", "token", "Lcom/ironsource/k4;", "Lcom/ironsource/k4;", "()Lcom/ironsource/k4;", C14128u3.f103863f, "Lcom/ironsource/j0;", "g", "Lcom/ironsource/j0;", "()Lcom/ironsource/j0;", "adInteraction", "Lcom/ironsource/ut;", "h", "Lcom/ironsource/ut;", "()Lcom/ironsource/ut;", "troubleshoot", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/x1$b;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "", "Lcom/ironsource/m7;", "eventManager", "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;Lcom/ironsource/x1$b;Ljava/util/List;Lcom/ironsource/m7;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13694lb implements InterfaceC14200w1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14237x1 wrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<InterfaceC14200w1> eventsInterfaces;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C14141ug init;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C14071sk load;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13924pt token;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final C13650k4 auction;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final C13609j0 adInteraction;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final C14154ut troubleshoot;

    public C13694lb(@NotNull IronSource.AD_UNIT adFormat, @NotNull C14237x1.b level, @NotNull List<? extends InterfaceC14200w1> eventsInterfaces, @Nullable AbstractC13734m7 abstractC13734m7) {
        Intrinsics.m151744j(adFormat, "adFormat");
        Intrinsics.m151744j(level, "level");
        Intrinsics.m151744j(eventsInterfaces, "eventsInterfaces");
        C14237x1 c14237x1 = new C14237x1(adFormat, level, this, abstractC13734m7);
        this.wrapper = c14237x1;
        this.eventsInterfaces = CollectionsKt.m151143r1(eventsInterfaces);
        C14141ug c14141ug = c14237x1.f104512f;
        Intrinsics.m151743i(c14141ug, "wrapper.init");
        this.init = c14141ug;
        C14071sk c14071sk = c14237x1.f104513g;
        Intrinsics.m151743i(c14071sk, "wrapper.load");
        this.load = c14071sk;
        C13924pt c13924pt = c14237x1.f104514h;
        Intrinsics.m151743i(c13924pt, "wrapper.token");
        this.token = c13924pt;
        C13650k4 c13650k4 = c14237x1.f104515i;
        Intrinsics.m151743i(c13650k4, "wrapper.auction");
        this.auction = c13650k4;
        C13609j0 c13609j0 = c14237x1.f104516j;
        Intrinsics.m151743i(c13609j0, "wrapper.adInteraction");
        this.adInteraction = c13609j0;
        C14154ut c14154ut = c14237x1.f104517k;
        Intrinsics.m151743i(c14154ut, "wrapper.troubleshoot");
        this.troubleshoot = c14154ut;
    }

    public /* synthetic */ C13694lb(IronSource.AD_UNIT ad_unit, C14237x1.b bVar, List list, AbstractC13734m7 abstractC13734m7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(ad_unit, bVar, (i3 & 4) != 0 ? CollectionsKt.m151042n() : list, (i3 & 8) != 0 ? null : abstractC13734m7);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13609j0 getAdInteraction() {
        return this.adInteraction;
    }

    @Override // com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@NotNull EnumC14126u1 event) {
        Intrinsics.m151744j(event, "event");
        HashMap map = new HashMap();
        Iterator<T> it = this.eventsInterfaces.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapMo94201a = ((InterfaceC14200w1) it.next()).mo94201a(event);
            Intrinsics.m151743i(mapMo94201a, "it.getEventsAdditionalDataMap(event)");
            map.putAll(mapMo94201a);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m95860a(@NotNull InterfaceC14200w1 eventInterface) {
        Intrinsics.m151744j(eventInterface, "eventInterface");
        this.eventsInterfaces.add(eventInterface);
    }

    /* JADX INFO: renamed from: a */
    public final void m95861a(boolean isPublisherLoad) {
        if (isPublisherLoad) {
            this.load.m98252a(true);
        } else {
            if (isPublisherLoad) {
                throw new NoWhenBranchMatchedException();
            }
            this.load.m98245a();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C13650k4 getAuction() {
        return this.auction;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<InterfaceC14200w1> m95863c() {
        return this.eventsInterfaces;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C14141ug getInit() {
        return this.init;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C14071sk getLoad() {
        return this.load;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final C13924pt getToken() {
        return this.token;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C14154ut getTroubleshoot() {
        return this.troubleshoot;
    }
}
