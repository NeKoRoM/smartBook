package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.json.C13832nb;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes11.dex */
public final class MoreObjects {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ToStringHelper {
        private final String className;
        private final C4072a holderHead;
        private C4072a holderTail;
        private boolean omitNullValues;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.MoreObjects$ToStringHelper$a */
        /* JADX INFO: loaded from: classes9.dex */
        private static final class C4072a {

            /* JADX INFO: renamed from: a */
            String f52540a;

            /* JADX INFO: renamed from: b */
            Object f52541b;

            /* JADX INFO: renamed from: c */
            C4072a f52542c;

            private C4072a() {
            }
        }

        private ToStringHelper(String str) {
            C4072a c4072a = new C4072a();
            this.holderHead = c4072a;
            this.holderTail = c4072a;
            this.omitNullValues = false;
            this.className = (String) Preconditions.checkNotNull(str);
        }

        private C4072a addHolder() {
            C4072a c4072a = new C4072a();
            this.holderTail.f52542c = c4072a;
            this.holderTail = c4072a;
            return c4072a;
        }

        private ToStringHelper addHolder(@NullableDecl Object obj) {
            addHolder().f52541b = obj;
            return this;
        }

        private ToStringHelper addHolder(String str, @NullableDecl Object obj) {
            C4072a c4072aAddHolder = addHolder();
            c4072aAddHolder.f52541b = obj;
            c4072aAddHolder.f52540a = (String) Preconditions.checkNotNull(str);
            return this;
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, char c3) {
            return addHolder(str, String.valueOf(c3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, double d3) {
            return addHolder(str, String.valueOf(d3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, float f3) {
            return addHolder(str, String.valueOf(f3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, int i3) {
            return addHolder(str, String.valueOf(i3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, long j3) {
            return addHolder(str, String.valueOf(j3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, @NullableDecl Object obj) {
            return addHolder(str, obj);
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String str, boolean z2) {
            return addHolder(str, String.valueOf(z2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(char c3) {
            return addHolder(String.valueOf(c3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(double d3) {
            return addHolder(String.valueOf(d3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(float f3) {
            return addHolder(String.valueOf(f3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(int i3) {
            return addHolder(String.valueOf(i3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(long j3) {
            return addHolder(String.valueOf(j3));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(@NullableDecl Object obj) {
            return addHolder(obj);
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(boolean z2) {
            return addHolder(String.valueOf(z2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public String toString() {
            boolean z2 = this.omitNullValues;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.className);
            sb.append('{');
            String str = "";
            for (C4072a c4072a = this.holderHead.f52542c; c4072a != null; c4072a = c4072a.f52542c) {
                Object obj = c4072a.f52541b;
                if (!z2 || obj != null) {
                    sb.append(str);
                    String str2 = c4072a.f52540a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append(C13832nb.f102278T);
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private MoreObjects() {
    }

    public static <T> T firstNonNull(@NullableDecl T t2, @NullableDecl T t3) {
        if (t2 != null) {
            return t2;
        }
        if (t3 != null) {
            return t3;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static ToStringHelper toStringHelper(Class<?> cls) {
        return new ToStringHelper(cls.getSimpleName());
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj.getClass().getSimpleName());
    }

    public static ToStringHelper toStringHelper(String str) {
        return new ToStringHelper(str);
    }
}
