package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ob */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\n\u000b\fJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ob;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "value", "", "size", "", "contains", "(Ljava/lang/Object;)Z", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13869ob<T> {

    /* JADX INFO: renamed from: com.ironsource.ob$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B7\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/ob$a;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/ob;", "", "value", "", "size", "", "contains", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a<T> implements InterfaceC13869ob<T> {

        @NotNull
        private final ArrayList<T> a;

        @NotNull
        private final ArrayList<T> b;

        public a(@NotNull ArrayList<T> a3, @NotNull ArrayList<T> b3) {
            Intrinsics.m151744j(a3, "a");
            Intrinsics.m151744j(b3, "b");
            this.a = a3;
            this.b = b3;
        }

        @Override // com.json.InterfaceC13869ob
        public boolean contains(T value) {
            return this.a.contains(value) || this.b.contains(value);
        }

        @Override // com.json.InterfaceC13869ob
        public int size() {
            return this.a.size() + this.b.size();
        }

        @Override // com.json.InterfaceC13869ob
        @NotNull
        public List<T> value() {
            return CollectionsKt.m151106T0(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ob$b */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B-\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00010\rj\b\u0012\u0004\u0012\u00028\u0001`\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00010\rj\b\u0012\u0004\u0012\u00028\u0001`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/ob$b;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/ob;", "", "value", "", "size", "", "contains", "(Ljava/lang/Object;)Z", "a", "Lcom/ironsource/ob;", "collection", "Ljava/util/Comparator;", "Lkotlin/Comparator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Comparator;", "comparator", "<init>", "(Lcom/ironsource/ob;Ljava/util/Comparator;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b<T> implements InterfaceC13869ob<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13869ob<T> collection;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Comparator<T> comparator;

        public b(@NotNull InterfaceC13869ob<T> collection, @NotNull Comparator<T> comparator) {
            Intrinsics.m151744j(collection, "collection");
            Intrinsics.m151744j(comparator, "comparator");
            this.collection = collection;
            this.comparator = comparator;
        }

        @Override // com.json.InterfaceC13869ob
        public boolean contains(T value) {
            return this.collection.contains(value);
        }

        @Override // com.json.InterfaceC13869ob
        public int size() {
            return this.collection.size();
        }

        @Override // com.json.InterfaceC13869ob
        @NotNull
        public List<T> value() {
            return CollectionsKt.m151116d1(this.collection.value(), this.comparator);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ob$c */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/ob$c;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/ob;", "", "value", "", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "", "contains", "(Ljava/lang/Object;)Z", "I", C13312b4.f99345i, "Ljava/util/List;", "origin", "collection", "<init>", "(Lcom/ironsource/ob;I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c<T> implements InterfaceC13869ob<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int maxEventsPerBatch;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<T> origin;

        public c(@NotNull InterfaceC13869ob<T> collection, int i3) {
            Intrinsics.m151744j(collection, "collection");
            this.maxEventsPerBatch = i3;
            this.origin = collection.value();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<T> m97216a() {
            int size = this.origin.size();
            int i3 = this.maxEventsPerBatch;
            if (size <= i3) {
                return CollectionsKt.m151042n();
            }
            List<T> list = this.origin;
            return list.subList(i3, list.size());
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final List<T> m97217b() {
            List<T> list = this.origin;
            return list.subList(0, RangesKt.m151907h(list.size(), this.maxEventsPerBatch));
        }

        @Override // com.json.InterfaceC13869ob
        public boolean contains(T value) {
            return this.origin.contains(value);
        }

        @Override // com.json.InterfaceC13869ob
        public int size() {
            return this.origin.size();
        }

        @Override // com.json.InterfaceC13869ob
        @NotNull
        public List<T> value() {
            return this.origin;
        }
    }

    boolean contains(T value);

    int size();

    @NotNull
    List<T> value();
}
