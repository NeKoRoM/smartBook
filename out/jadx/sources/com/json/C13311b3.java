package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.b3 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0017\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\"\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0016J#\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u0010J\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0006\u0010!\"\u0004\b\r\u0010\"¨\u0006&"}, m150671d2 = {"Lcom/ironsource/b3;", "Lcom/ironsource/j3;", "", "Lcom/ironsource/g3;", "list", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lcom/unity3d/ironsourceads/internal/analytics/EventCode;", "code", "", "arrayList", "", "a", "", "analyticsEventEntity", "([Lcom/ironsource/g3;)V", "Lcom/ironsource/e3;", "Lcom/ironsource/e3;", "eventBaseData", "Lcom/ironsource/ge;", "Lcom/ironsource/ge;", "eventsManager", "Lcom/ironsource/dl;", "c", "Lcom/ironsource/dl;", "eventsMapper", "Lcom/ironsource/k9;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/k9;", "currentTimeProvider", "e", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "additionalData", "<init>", "(Lcom/ironsource/e3;Lcom/ironsource/ge;Lcom/ironsource/dl;Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public class C13311b3 implements InterfaceC13612j3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13421e3 eventBaseData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13513ge eventsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13402dl<Integer, Integer> eventsMapper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private List<InterfaceC13502g3> additionalData;

    public C13311b3(@NotNull InterfaceC13421e3 eventBaseData, @NotNull InterfaceC13513ge eventsManager, @NotNull InterfaceC13402dl<Integer, Integer> eventsMapper, @NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(eventBaseData, "eventBaseData");
        Intrinsics.m151744j(eventsManager, "eventsManager");
        Intrinsics.m151744j(eventsMapper, "eventsMapper");
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.eventBaseData = eventBaseData;
        this.eventsManager = eventsManager;
        this.eventsMapper = eventsMapper;
        this.currentTimeProvider = currentTimeProvider;
        this.additionalData = new ArrayList();
    }

    public /* synthetic */ C13311b3(InterfaceC13421e3 interfaceC13421e3, InterfaceC13513ge interfaceC13513ge, InterfaceC13402dl interfaceC13402dl, InterfaceC13655k9 interfaceC13655k9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC13421e3, interfaceC13513ge, interfaceC13402dl, (i3 & 8) != 0 ? new InterfaceC13655k9.a() : interfaceC13655k9);
    }

    /* JADX INFO: renamed from: b */
    private final JSONObject m93621b(List<? extends InterfaceC13502g3> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC13502g3) it.next()).mo94529a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    @Override // com.json.InterfaceC13612j3
    /* JADX INFO: renamed from: a */
    public void mo93622a() {
        this.additionalData.clear();
    }

    @Override // com.json.InterfaceC13612j3
    /* JADX INFO: renamed from: a */
    public void mo93623a(int code, @NotNull List<InterfaceC13502g3> arrayList) {
        Intrinsics.m151744j(arrayList, "arrayList");
        try {
            Iterator<T> it = this.eventBaseData.mo94175a().iterator();
            while (it.hasNext()) {
                arrayList.add((InterfaceC13502g3) it.next());
            }
            Iterator<T> it2 = this.additionalData.iterator();
            while (it2.hasNext()) {
                arrayList.add((InterfaceC13502g3) it2.next());
            }
            this.eventsManager.mo94818a(new C13657kb(this.eventsMapper.mo94304a(Integer.valueOf(code)).intValue(), this.currentTimeProvider.mo95675a(), m93621b(arrayList)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            System.out.println((Object) ("LogRemote | Exception: " + e3.getMessage()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m93624a(@NotNull List<InterfaceC13502g3> list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.additionalData = list;
    }

    @Override // com.json.InterfaceC13612j3
    /* JADX INFO: renamed from: a */
    public void mo93625a(@NotNull InterfaceC13502g3... analyticsEventEntity) {
        Intrinsics.m151744j(analyticsEventEntity, "analyticsEventEntity");
        for (InterfaceC13502g3 interfaceC13502g3 : analyticsEventEntity) {
            this.additionalData.add(interfaceC13502g3);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<InterfaceC13502g3> m93626b() {
        return this.additionalData;
    }
}
