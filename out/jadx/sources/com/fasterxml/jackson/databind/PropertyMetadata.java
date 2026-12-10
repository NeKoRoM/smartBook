package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyMetadata implements Serializable {

    /* JADX INFO: renamed from: j */
    public static final PropertyMetadata f70159j = new PropertyMetadata(Boolean.TRUE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: k */
    public static final PropertyMetadata f70160k = new PropertyMetadata(Boolean.FALSE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: l */
    public static final PropertyMetadata f70161l = new PropertyMetadata(null, null, null, null, null, null, null);

    /* JADX INFO: renamed from: b */
    protected final Boolean f70162b;

    /* JADX INFO: renamed from: c */
    protected final String f70163c;

    /* JADX INFO: renamed from: d */
    protected final Integer f70164d;

    /* JADX INFO: renamed from: f */
    protected final String f70165f;

    /* JADX INFO: renamed from: g */
    protected final transient MergeInfo f70166g;

    /* JADX INFO: renamed from: h */
    protected Nulls f70167h;

    /* JADX INFO: renamed from: i */
    protected Nulls f70168i;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class MergeInfo {

        /* JADX INFO: renamed from: a */
        public final AnnotatedMember f70169a;

        /* JADX INFO: renamed from: b */
        public final boolean f70170b;

        protected MergeInfo(AnnotatedMember annotatedMember, boolean z2) {
            this.f70169a = annotatedMember;
            this.f70170b = z2;
        }

        /* JADX INFO: renamed from: a */
        public static MergeInfo m63326a(AnnotatedMember annotatedMember) {
            return new MergeInfo(annotatedMember, true);
        }

        /* JADX INFO: renamed from: b */
        public static MergeInfo m63327b(AnnotatedMember annotatedMember) {
            return new MergeInfo(annotatedMember, false);
        }

        /* JADX INFO: renamed from: c */
        public static MergeInfo m63328c(AnnotatedMember annotatedMember) {
            return new MergeInfo(annotatedMember, false);
        }
    }

    protected PropertyMetadata(Boolean bool, String str, Integer num, String str2, MergeInfo mergeInfo, Nulls nulls, Nulls nulls2) {
        this.f70162b = bool;
        this.f70163c = str;
        this.f70164d = num;
        this.f70165f = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f70166g = mergeInfo;
        this.f70167h = nulls;
        this.f70168i = nulls2;
    }

    /* JADX INFO: renamed from: a */
    public static PropertyMetadata m63316a(Boolean bool, String str, Integer num, String str2) {
        if (str != null || num != null || str2 != null) {
            return new PropertyMetadata(bool, str, num, str2, null, null, null);
        }
        if (bool == null) {
            return f70161l;
        }
        return bool.booleanValue() ? f70159j : f70160k;
    }

    /* JADX INFO: renamed from: b */
    public Nulls m63317b() {
        return this.f70168i;
    }

    /* JADX INFO: renamed from: c */
    public Integer m63318c() {
        return this.f70164d;
    }

    /* JADX INFO: renamed from: d */
    public MergeInfo m63319d() {
        return this.f70166g;
    }

    /* JADX INFO: renamed from: e */
    public Nulls m63320e() {
        return this.f70167h;
    }

    /* JADX INFO: renamed from: f */
    public boolean m63321f() {
        return this.f70164d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m63322g() {
        Boolean bool = this.f70162b;
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public PropertyMetadata m63323i(String str) {
        return new PropertyMetadata(this.f70162b, str, this.f70164d, this.f70165f, this.f70166g, this.f70167h, this.f70168i);
    }

    /* JADX INFO: renamed from: j */
    public PropertyMetadata m63324j(MergeInfo mergeInfo) {
        return new PropertyMetadata(this.f70162b, this.f70163c, this.f70164d, this.f70165f, mergeInfo, this.f70167h, this.f70168i);
    }

    /* JADX INFO: renamed from: k */
    public PropertyMetadata m63325k(Nulls nulls, Nulls nulls2) {
        return new PropertyMetadata(this.f70162b, this.f70163c, this.f70164d, this.f70165f, this.f70166g, nulls, nulls2);
    }
}
