package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.json.C13832nb;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MoreObjects {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a */
        private final String f86024a;

        /* JADX INFO: renamed from: b */
        private final ValueHolder f86025b;

        /* JADX INFO: renamed from: c */
        private ValueHolder f86026c;

        /* JADX INFO: renamed from: d */
        private boolean f86027d;

        /* JADX INFO: renamed from: e */
        private boolean f86028e;

        /* JADX INFO: loaded from: classes7.dex */
        private static final class UnconditionalValueHolder extends ValueHolder {
            private UnconditionalValueHolder() {
                super();
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        private static class ValueHolder {

            /* JADX INFO: renamed from: a */
            String f86029a;

            /* JADX INFO: renamed from: b */
            Object f86030b;

            /* JADX INFO: renamed from: c */
            ValueHolder f86031c;

            private ValueHolder() {
            }
        }

        private ToStringHelper(String str) {
            ValueHolder valueHolder = new ValueHolder();
            this.f86025b = valueHolder;
            this.f86026c = valueHolder;
            this.f86027d = false;
            this.f86028e = false;
            this.f86024a = (String) Preconditions.m79303q(str);
        }

        /* JADX INFO: renamed from: e */
        private ValueHolder m79260e() {
            ValueHolder valueHolder = new ValueHolder();
            this.f86026c.f86031c = valueHolder;
            this.f86026c = valueHolder;
            return valueHolder;
        }

        /* JADX INFO: renamed from: f */
        private ToStringHelper m79261f(Object obj) {
            m79260e().f86030b = obj;
            return this;
        }

        /* JADX INFO: renamed from: g */
        private ToStringHelper m79262g(String str, Object obj) {
            ValueHolder valueHolderM79260e = m79260e();
            valueHolderM79260e.f86030b = obj;
            valueHolderM79260e.f86029a = (String) Preconditions.m79303q(str);
            return this;
        }

        /* JADX INFO: renamed from: h */
        private UnconditionalValueHolder m79263h() {
            UnconditionalValueHolder unconditionalValueHolder = new UnconditionalValueHolder();
            this.f86026c.f86031c = unconditionalValueHolder;
            this.f86026c = unconditionalValueHolder;
            return unconditionalValueHolder;
        }

        /* JADX INFO: renamed from: i */
        private ToStringHelper m79264i(String str, Object obj) {
            UnconditionalValueHolder unconditionalValueHolderM79263h = m79263h();
            unconditionalValueHolderM79263h.f86030b = obj;
            unconditionalValueHolderM79263h.f86029a = (String) Preconditions.m79303q(str);
            return this;
        }

        /* JADX INFO: renamed from: k */
        private static boolean m79265k(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Optional) {
                return !((Optional) obj).mo79158c();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: a */
        public ToStringHelper m79266a(String str, double d3) {
            return m79264i(str, String.valueOf(d3));
        }

        /* JADX INFO: renamed from: b */
        public ToStringHelper m79267b(String str, int i3) {
            return m79264i(str, String.valueOf(i3));
        }

        /* JADX INFO: renamed from: c */
        public ToStringHelper m79268c(String str, long j3) {
            return m79264i(str, String.valueOf(j3));
        }

        /* JADX INFO: renamed from: d */
        public ToStringHelper m79269d(String str, Object obj) {
            return m79262g(str, obj);
        }

        /* JADX INFO: renamed from: j */
        public ToStringHelper m79270j(Object obj) {
            return m79261f(obj);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0031  */
        /* JADX WARN: Code duplicated, block: B:14:0x0038  */
        /* JADX WARN: Code duplicated, block: B:16:0x0042  */
        /* JADX WARN: Code duplicated, block: B:19:0x005e  */
        public String toString() {
            String str;
            boolean z2 = this.f86027d;
            boolean z3 = this.f86028e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f86024a);
            sb.append('{');
            String str2 = "";
            for (ValueHolder valueHolder = this.f86025b.f86031c; valueHolder != null; valueHolder = valueHolder.f86031c) {
                Object obj = valueHolder.f86030b;
                if (valueHolder instanceof UnconditionalValueHolder) {
                    sb.append(str2);
                    str = valueHolder.f86029a;
                    if (str != null) {
                        sb.append(str);
                        sb.append(C13832nb.f102278T);
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z2) {
                        sb.append(str2);
                        str = valueHolder.f86029a;
                        if (str != null) {
                            sb.append(str);
                            sb.append(C13832nb.f102278T);
                        }
                        if (obj == null) {
                            sb.append(obj);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z3 || !m79265k(obj)) {
                    sb.append(str2);
                    str = valueHolder.f86029a;
                    if (str != null) {
                        sb.append(str);
                        sb.append(C13832nb.f102278T);
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m79257a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* JADX INFO: renamed from: b */
    public static ToStringHelper m79258b(Class cls) {
        return new ToStringHelper(cls.getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    public static ToStringHelper m79259c(Object obj) {
        return new ToStringHelper(obj.getClass().getSimpleName());
    }
}
