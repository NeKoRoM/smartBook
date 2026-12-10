package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r6 */
/* JADX INFO: loaded from: classes5.dex */
public class C20961r6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final EnumC21177z6 f148543a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Long f148544b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Long f148545c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Integer f148546d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final Long f148547e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Boolean f148548f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final Long f148549g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final Long f148550h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r6$b */
    /* JADX INFO: loaded from: classes.dex */
    static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Long f148551a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private EnumC21177z6 f148552b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Long f148553c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Long f148554d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private Integer f148555e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private Long f148556f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private Boolean f148557g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private Long f148558h;

        private b(C21015t6 c21015t6) {
            this.f148552b = c21015t6.m133004b();
            this.f148555e = c21015t6.m133003a();
        }

        /* JADX INFO: renamed from: a */
        public b m132862a(Boolean bool) {
            this.f148557g = bool;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m132863a(Long l2) {
            this.f148554d = l2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m132864b(Long l2) {
            this.f148556f = l2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m132865c(Long l2) {
            this.f148553c = l2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m132866d(Long l2) {
            this.f148558h = l2;
            return this;
        }
    }

    private C20961r6(b bVar) {
        this.f148543a = bVar.f148552b;
        this.f148546d = bVar.f148555e;
        this.f148544b = bVar.f148553c;
        this.f148545c = bVar.f148554d;
        this.f148547e = bVar.f148556f;
        this.f148548f = bVar.f148557g;
        this.f148549g = bVar.f148558h;
        this.f148550h = bVar.f148551a;
    }

    /* JADX INFO: renamed from: a */
    public int m132847a(int i3) {
        Integer num = this.f148546d;
        return num == null ? i3 : num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public long m132848a(long j3) {
        Long l2 = this.f148545c;
        return l2 == null ? j3 : l2.longValue();
    }

    /* JADX INFO: renamed from: a */
    public EnumC21177z6 m132849a() {
        return this.f148543a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m132850a(boolean z2) {
        Boolean bool = this.f148548f;
        return bool == null ? z2 : bool.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public long m132851b(long j3) {
        Long l2 = this.f148547e;
        return l2 == null ? j3 : l2.longValue();
    }

    /* JADX INFO: renamed from: c */
    public long m132852c(long j3) {
        Long l2 = this.f148544b;
        return l2 == null ? j3 : l2.longValue();
    }

    /* JADX INFO: renamed from: d */
    public long m132853d(long j3) {
        Long l2 = this.f148550h;
        return l2 == null ? j3 : l2.longValue();
    }

    /* JADX INFO: renamed from: e */
    public long m132854e(long j3) {
        Long l2 = this.f148549g;
        return l2 == null ? j3 : l2.longValue();
    }
}
