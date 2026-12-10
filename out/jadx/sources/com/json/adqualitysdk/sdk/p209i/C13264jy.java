package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jy */
/* JADX INFO: loaded from: classes3.dex */
public final class C13264jy {

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jy$a */
    /* JADX INFO: loaded from: classes5.dex */
    static class a implements InvocationHandler {

        /* JADX INFO: renamed from: ﮐ */
        private static int f98987 = 0;

        /* JADX INFO: renamed from: ﱡ */
        private static boolean f98988 = true;

        /* JADX INFO: renamed from: ﺙ */
        private static int f98989 = 1;

        /* JADX INFO: renamed from: ﻛ */
        private static char[] f98990 = {'i', 139, 136, 145, 146, 'n', 141, 130, 133, 140, '^', '9', 135, 143, 132, '~', 'z', '}', 'j', 142, 134, 129, 'S', 128, '|', ']', '\\', '{'};

        /* JADX INFO: renamed from: ｋ */
        private static int f98991 = 25;

        /* JADX INFO: renamed from: ﾇ */
        private static boolean f98992 = true;

        /* JADX INFO: renamed from: ﻐ */
        private Object f98993;

        /* JADX INFO: renamed from: ﾒ */
        private b f98994;

        a(Object obj, b bVar) {
            this.f98993 = obj;
            this.f98994 = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0032 A[PHI: r5
          0x0032: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v11 java.lang.String) binds: [B:10:0x002f, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:15:0x004c  */
        /* JADX WARN: Code duplicated, block: B:17:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0065  */
        /* JADX INFO: renamed from: ﻐ */
        private Object m93217(Method method) {
            String name;
            Object objM93220;
            int i3;
            int i4 = (f98987 + 63) % 128;
            f98989 = i4;
            if (method != null) {
                int i5 = i4 + 71;
                f98987 = i5 % 128;
                if (i5 % 2 != 0) {
                    name = method.getName();
                    int i6 = 46 / 0;
                    if (name.hashCode() == 1622498214) {
                        if (name.equals(m93221(null, null, 126 - MotionEvent.axisFromString(""), "\u008f\u0099\u0091\u009c\u0089\u0089\u0091\u009b\u0092\u0090\u0087\u0091\u0082\u0083\u0099\u0090\u009a\u0087\u0090\u0098").intern())) {
                            f98989 = (f98987 + 87) % 128;
                            objM93220 = m93220();
                            i3 = f98989 + 99;
                            f98987 = i3 % 128;
                            if (i3 % 2 == 0) {
                                return objM93220;
                            }
                            throw null;
                        }
                    }
                } else {
                    name = method.getName();
                    if (name.hashCode() == 1622498214) {
                        if (name.equals(m93221(null, null, 126 - MotionEvent.axisFromString(""), "\u008f\u0099\u0091\u009c\u0089\u0089\u0091\u009b\u0092\u0090\u0087\u0091\u0082\u0083\u0099\u0090\u009a\u0087\u0090\u0098").intern())) {
                            f98989 = (f98987 + 87) % 128;
                            objM93220 = m93220();
                            i3 = f98989 + 99;
                            f98987 = i3 % 128;
                            if (i3 % 2 == 0) {
                                return objM93220;
                            }
                            throw null;
                        }
                    }
                }
            }
            int i7 = f98987 + 39;
            f98989 = i7 % 128;
            if (i7 % 2 != 0) {
                return null;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004f A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:11:0x0025, B:20:0x004f, B:21:0x005a, B:22:0x0062, B:16:0x0037, B:25:0x0070), top: B:30:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:11:0x0025, B:20:0x004f, B:21:0x005a, B:22:0x0062, B:16:0x0037, B:25:0x0070), top: B:30:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x0035, PHI: r5
          0x0062: PHI (r5v5 java.lang.Object) = (r5v4 java.lang.Object), (r5v14 java.lang.Object) binds: [B:17:0x0041, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:11:0x0025, B:20:0x004f, B:21:0x005a, B:22:0x0062, B:16:0x0037, B:25:0x0070), top: B:30:0x0010 }] */
        /* JADX INFO: renamed from: ﻐ */
        private static Object[] m93218(Object[] objArr) {
            Object obj;
            int i3;
            int i4 = f98987 + 17;
            f98989 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (objArr != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = objArr.length;
                    for (int i5 = 0; i5 < length; i5++) {
                        int i6 = f98987 + 89;
                        f98989 = i6 % 128;
                        if (i6 % 2 == 0) {
                            obj = objArr[i5];
                            int i7 = 71 / 0;
                            if (Proxy.isProxyClass(obj.getClass())) {
                                i3 = f98989 + 43;
                                f98987 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    arrayList.add(Proxy.getInvocationHandler(obj));
                                    int i8 = 33 / 0;
                                } else {
                                    arrayList.add(Proxy.getInvocationHandler(obj));
                                }
                            } else {
                                arrayList.add(obj);
                                f98989 = (f98987 + 31) % 128;
                            }
                        } else {
                            obj = objArr[i5];
                            if (Proxy.isProxyClass(obj.getClass())) {
                                i3 = f98989 + 43;
                                f98987 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    arrayList.add(Proxy.getInvocationHandler(obj));
                                    int i9 = 33 / 0;
                                } else {
                                    arrayList.add(Proxy.getInvocationHandler(obj));
                                }
                            } else {
                                arrayList.add(obj);
                                f98989 = (f98987 + 31) % 128;
                            }
                        }
                    }
                    return arrayList.toArray();
                } catch (Throwable th) {
                    C13262jw.m93190(m93221(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m93221(null, null, 127 - Gravity.getAbsoluteGravity(0, 0), "\u008a\u0098\u0082\u0091\u008c\u008d\u0083\u0088\u0087\u0091\u0099\u0083\u008e\u008d\u0088\u008c\u0098\u008d\u0088\u0087\u0087\u0090\u0098\u008c\u0082\u0083\u0082\u0082\u008b").intern(), th, true);
                }
            }
            return objArr;
        }

        /* JADX INFO: renamed from: ﻛ */
        private static boolean m93219(Method method) {
            byte b3;
            f98989 = (f98987 + 91) % 128;
            String name = method.getName();
            if (name.hashCode() == 1622498214 && name.equals(m93221(null, null, View.MeasureSpec.makeMeasureSpec(0, 0) + 127, "\u008f\u0099\u0091\u009c\u0089\u0089\u0091\u009b\u0092\u0090\u0087\u0091\u0082\u0083\u0099\u0090\u009a\u0087\u0090\u0098").intern())) {
                int i3 = f98987 + 99;
                f98989 = i3 % 128;
                b3 = i3 % 2 == 0 ? (byte) 1 : (byte) 0;
            } else {
                b3 = -1;
            }
            if (b3 != 0) {
                return false;
            }
            int i4 = f98987 + 121;
            f98989 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return true;
        }

        /* JADX INFO: renamed from: ｋ */
        private Object m93220() {
            Object obj;
            int i3 = f98989;
            int i4 = i3 + 121;
            f98987 = i4 % 128;
            if (i4 % 2 != 0) {
                obj = this.f98993;
                int i5 = 56 / 0;
            } else {
                obj = this.f98993;
            }
            int i6 = i3 + 13;
            f98987 = i6 % 128;
            if (i6 % 2 == 0) {
                return obj;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m93221(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13273o.f99039) {
                try {
                    char[] cArr2 = f98990;
                    int i4 = f98991;
                    if (f98988) {
                        int length = bArr.length;
                        C13273o.f99038 = length;
                        char[] cArr3 = new char[length];
                        C13273o.f99037 = 0;
                        while (C13273o.f99037 < C13273o.f99038) {
                            int i5 = C13273o.f99037;
                            int i6 = C13273o.f99038 - 1;
                            int i7 = C13273o.f99037;
                            cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                            C13273o.f99037 = i7 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f98992) {
                        int length2 = cArr.length;
                        C13273o.f99038 = length2;
                        char[] cArr4 = new char[length2];
                        C13273o.f99037 = 0;
                        while (C13273o.f99037 < C13273o.f99038) {
                            int i8 = C13273o.f99037;
                            int i9 = C13273o.f99038 - 1;
                            int i10 = C13273o.f99037;
                            cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                            C13273o.f99037 = i10 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    C13273o.f99038 = length3;
                    char[] cArr5 = new char[length3];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i11 = C13273o.f99037;
                        int i12 = C13273o.f99038 - 1;
                        int i13 = C13273o.f99037;
                        cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                        C13273o.f99037 = i13 + 1;
                    }
                    return new String(cArr5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String strIntern;
            if (!(!m93219(method))) {
                f98987 = (f98989 + InterfaceC13347c3.d.b.f99516g) % 128;
                try {
                    return m93217(method);
                } catch (Throwable th) {
                    String strIntern2 = m93221(null, null, 127 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m93221(null, null, ExpandableListView.getPackedPositionGroup(0L) + 127, "\u008c\u0092\u0083\u0096\u0087\u0090\u0095\u008c\u0085\u0087\u0088\u0089\u0091\u0094\u0093\u0092\u0091\u008c\u0090\u008f\u0083\u008e\u008d\u0088\u008c\u0082\u0083\u0082\u0082\u008b").intern());
                    sb.append(method.getName());
                    C13262jw.m93190(strIntern2, sb.toString(), th, true);
                    return null;
                }
            }
            try {
                this.f98994.mo92253(obj, method, objArr);
            } catch (Throwable th2) {
                String strIntern3 = m93221(null, null, Color.alpha(0) + 127, "\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m93221(null, null, TextUtils.getOffsetAfter("", 0) + 127, "\u008c\u0097\u0082\u0090\u008d\u0090\u0087\u008a\u0088\u0089\u008c\u0090\u008f\u0083\u008e\u008d\u0088\u008c\u0082\u0083\u0082\u0082\u008b").intern());
                Object obj2 = this.f98993;
                if (obj2 != null) {
                    strIntern = obj2.toString();
                    f98989 = (f98987 + 21) % 128;
                } else {
                    strIntern = m93221(null, null, 127 - View.MeasureSpec.getMode(0), "\u0089\u0089\u0094\u008d").intern();
                }
                sb2.append(strIntern);
                sb2.append(m93221(null, null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u0097\u0092\u0083\u0096\u0087\u0090\u0095\u008c").intern());
                sb2.append(method.getName());
                C13262jw.m93190(strIntern3, sb2.toString(), th2, true);
            }
            Object obj3 = this.f98993;
            if (obj3 != null) {
                f98989 = (f98987 + 45) % 128;
                return method.invoke(obj3, objArr);
            }
            if (!Object.class.equals(method.getDeclaringClass())) {
                return null;
            }
            int i3 = f98989 + 25;
            f98987 = i3 % 128;
            if (i3 % 2 == 0) {
                return method.invoke(this, m93218(objArr));
            }
            Object objInvoke = method.invoke(this, m93218(objArr));
            int i4 = 35 / 0;
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jy$b */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        /* JADX INFO: renamed from: ﻛ */
        void mo92253(Object obj, Method method, Object[] objArr);
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Object m93215(Class<?> cls, Object obj, b bVar) {
        return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls, InterfaceC13183gy.class}, new a(obj, bVar));
    }

    /* JADX INFO: renamed from: ﾒ */
    public static boolean m93216(Object obj) {
        return obj != null && Proxy.isProxyClass(obj.getClass()) && (obj instanceof InterfaceC13183gy);
    }
}
