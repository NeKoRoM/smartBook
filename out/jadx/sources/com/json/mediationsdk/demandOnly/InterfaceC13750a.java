package com.json.mediationsdk.demandOnly;

import com.json.C13467f5;
import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001:\u0001\bJ\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "isEmpty", "instanceName", "Lcom/ironsource/f5;", "a", "", "index", "get", "", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13750a {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.a$a */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/a$a;", "Lcom/ironsource/mediationsdk/demandOnly/a;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "isEmpty", "instanceName", "Lcom/ironsource/f5;", "a", "", "index", "get", "", "Ljava/util/List;", C13748d.f101434g, "<init>", "(Ljava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class a implements InterfaceC13750a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final List<C13467f5> waterfall;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(@NotNull List<C13467f5> waterfall) {
            Intrinsics.m151744j(waterfall, "waterfall");
            this.waterfall = waterfall;
        }

        public /* synthetic */ a(List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? new ArrayList() : list);
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13750a
        @Nullable
        /* JADX INFO: renamed from: a */
        public C13467f5 mo96276a(@NotNull String instanceName) {
            Object next;
            Intrinsics.m151744j(instanceName, "instanceName");
            Iterator<T> it = this.waterfall.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m151739e(((C13467f5) next).m94605c(), instanceName)) {
                    return (C13467f5) next;
                }
            }
            next = null;
            return (C13467f5) next;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13750a
        @NotNull
        /* JADX INFO: renamed from: a */
        public List<C13467f5> mo96277a() {
            return this.waterfall;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13750a
        @NotNull
        /* JADX INFO: renamed from: b */
        public String mo96278b() {
            if (this.waterfall.isEmpty()) {
                return "";
            }
            return '1' + ((C13467f5) CollectionsKt.m151148u0(this.waterfall)).m94605c();
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13750a
        @Nullable
        public C13467f5 get(int index) {
            if (index < 0 || index >= this.waterfall.size()) {
                return null;
            }
            return this.waterfall.get(index);
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13750a
        public boolean isEmpty() {
            return this.waterfall.isEmpty();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C13467f5 mo96276a(@NotNull String instanceName);

    @NotNull
    /* JADX INFO: renamed from: a */
    List<C13467f5> mo96277a();

    @NotNull
    /* JADX INFO: renamed from: b */
    String mo96278b();

    @Nullable
    C13467f5 get(int index);

    boolean isEmpty();
}
