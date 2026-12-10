package com.json;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.a3 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u000e\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/a3;", "Lcom/ironsource/wr;", "Lorg/json/JSONArray;", "", "Lcom/ironsource/z2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", NotificationCompat.CATEGORY_EVENT, "", "Lcom/ironsource/vr;", C14170v8.a.f104004s, "", "Ljava/util/List;", "records", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C12908a3 implements InterfaceC14226wr<JSONArray> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<C14312z2> records = new ArrayList();

    /* JADX INFO: renamed from: com.ironsource.a3$a */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f95352a;

        static {
            int[] iArr = new int[EnumC14189vr.values().length];
            try {
                iArr[EnumC14189vr.FullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC14189vr.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f95352a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private final List<C14312z2> m90661a() {
        List<C14312z2> list = this.records;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C14312z2 c14312z2 = (C14312z2) obj;
            if (c14312z2.getRecordType() != EnumC14115tr.LoadSuccess && c14312z2.getRecordType() != EnumC14115tr.LoadRequest) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C14312z2) it.next()).getAdInstanceId());
        }
        Set setT1 = CollectionsKt.m151147t1(arrayList2);
        List<C14312z2> list2 = this.records;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            C14312z2 c14312z3 = (C14312z2) obj2;
            if (c14312z3.getRecordType() == EnumC14115tr.LoadSuccess && !setT1.contains(c14312z3.getAdInstanceId())) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: b */
    private final List<C14312z2> m90662b() {
        List<C14312z2> list = this.records;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C14312z2) obj).getRecordType() != EnumC14115tr.LoadRequest) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m90663a(@NotNull C14312z2 event) {
        Intrinsics.m151744j(event, "event");
        this.records.add(event);
    }

    @Override // com.json.InterfaceC13871od
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONArray mo90658a(@NotNull EnumC14189vr mode) {
        Intrinsics.m151744j(mode, "mode");
        int i3 = a.f95352a[mode.ordinal()];
        if (i3 == 1) {
            List<C14312z2> listM90662b = m90662b();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM90662b, 10));
            Iterator<T> it = listM90662b.iterator();
            while (it.hasNext()) {
                arrayList.add(((C14312z2) it.next()).m99098d());
            }
            return new JSONArray((Collection) arrayList);
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<C14312z2> listM90661a = m90661a();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM90661a, 10));
        Iterator<T> it2 = listM90661a.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C14312z2) it2.next()).m99097c());
        }
        return new JSONArray((Collection) arrayList2);
    }
}
