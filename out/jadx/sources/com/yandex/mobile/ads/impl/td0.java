package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@JvmName
public final class td0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final ByteString f158742a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final ByteString f158743b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f158742a = companion.encodeUtf8("\"\\");
        f158743b = companion.encodeUtf8("\t ,=");
    }

    /* JADX INFO: renamed from: a */
    private static final String m141057a(Buffer buffer) {
        long jIndexOfElement = buffer.indexOfElement(f158743b);
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        if (jIndexOfElement != 0) {
            return buffer.readUtf8(jIndexOfElement);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ArrayList m141058a(@NotNull nb0 nb0Var, @NotNull String headerName) {
        Intrinsics.m151744j(nb0Var, "<this>");
        Intrinsics.m151744j(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = nb0Var.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (StringsKt.m157954A(headerName, nb0Var.m139095a(i3), true)) {
                try {
                    m141060a(new Buffer().writeUtf8(nb0Var.m139098b(i3)), arrayList);
                } catch (EOFException e3) {
                    qb1.f157237a.getClass();
                    qb1.m140020a(5, "Unable to parse challenge", e3);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static final void m141059a(@NotNull InterfaceC21562eq interfaceC21562eq, @NotNull be0 url, @NotNull nb0 headers) {
        Intrinsics.m151744j(interfaceC21562eq, "<this>");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        if (interfaceC21562eq == InterfaceC21562eq.f152045a) {
            return;
        }
        int i3 = C21421cq.f151110n;
        List<C21421cq> listM135006a = C21421cq.a.m135006a(url, headers);
        if (listM135006a.isEmpty()) {
            return;
        }
        interfaceC21562eq.mo135532a(url, listM135006a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x010a A[EDGE_INSN: B:76:0x010a->B:64:0x010a BREAK  A[LOOP:2: B:22:0x0073->B:63:0x0107], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static final void m141060a(Buffer buffer, ArrayList arrayList) throws EOFException {
        String strM141057a;
        while (true) {
            String strM141057a2 = null;
            while (true) {
                if (strM141057a2 == null) {
                    m141062b(buffer);
                    strM141057a2 = m141057a(buffer);
                    if (strM141057a2 == null) {
                        return;
                    }
                }
                boolean zM141062b = m141062b(buffer);
                String strM141057a3 = m141057a(buffer);
                if (strM141057a3 == null) {
                    if (buffer.exhausted()) {
                        arrayList.add(new C21353bm(strM141057a2, MapsKt.m151206k()));
                        return;
                    }
                    return;
                }
                int iM141829a = v12.m141829a(buffer);
                boolean zM141062b2 = m141062b(buffer);
                if (zM141062b || !(zM141062b2 || buffer.exhausted())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iM141829a2 = v12.m141829a(buffer) + iM141829a;
                    while (true) {
                        if (strM141057a3 != null) {
                            if (iM141829a2 != 0) {
                                break;
                                break;
                            }
                            if (iM141829a2 <= 1) {
                                return;
                            }
                            if (buffer.exhausted()) {
                                strM141057a = m141057a(buffer);
                            } else {
                                strM141057a = m141057a(buffer);
                            }
                            if (strM141057a != null) {
                                return;
                            }
                            if (m141062b(buffer)) {
                            }
                            strM141057a3 = null;
                        } else {
                            strM141057a3 = m141057a(buffer);
                            if (!m141062b(buffer)) {
                                iM141829a2 = v12.m141829a(buffer);
                                if (iM141829a2 != 0) {
                                    break;
                                }
                                if (iM141829a2 <= 1 || m141062b(buffer)) {
                                    return;
                                }
                                if (buffer.exhausted() || buffer.getByte(0L) != 34) {
                                    strM141057a = m141057a(buffer);
                                } else {
                                    if (buffer.readByte() != 34) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    Buffer buffer2 = new Buffer();
                                    while (true) {
                                        long jIndexOfElement = buffer.indexOfElement(f158742a);
                                        if (jIndexOfElement != -1) {
                                            if (buffer.getByte(jIndexOfElement) == 34) {
                                                buffer2.write(buffer, jIndexOfElement);
                                                buffer.readByte();
                                                strM141057a = buffer2.readUtf8();
                                                break;
                                            } else if (buffer.size() != jIndexOfElement + 1) {
                                                buffer2.write(buffer, jIndexOfElement);
                                                buffer.readByte();
                                                buffer2.write(buffer, 1L);
                                            }
                                        }
                                        strM141057a = null;
                                        break;
                                    }
                                }
                                if (strM141057a != null || ((String) linkedHashMap.put(strM141057a3, strM141057a)) != null) {
                                    return;
                                }
                                if (m141062b(buffer) && !buffer.exhausted()) {
                                    return;
                                } else {
                                    strM141057a3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    arrayList.add(new C21353bm(strM141057a2, linkedHashMap));
                    strM141057a2 = strM141057a3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strM141057a3 + StringsKt.m157959F(C14170v8.i.f104242b, iM141829a));
                    Intrinsics.m151743i(mapSingletonMap, "singletonMap(...)");
                    arrayList.add(new C21353bm(strM141057a2, mapSingletonMap));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m141061a(@NotNull ik1 ik1Var) {
        Intrinsics.m151744j(ik1Var, "<this>");
        if (Intrinsics.m151739e(ik1Var.m137518o().m138600f(), "HEAD")) {
            return false;
        }
        int iM137507d = ik1Var.m137507d();
        return (((iM137507d >= 100 && iM137507d < 200) || iM137507d == 204 || iM137507d == 304) && v12.m141833a(ik1Var) == -1 && !StringsKt.m157954A("chunked", ik1.m137503a(ik1Var, "Transfer-Encoding"), true)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m141062b(Buffer buffer) throws EOFException {
        boolean z2 = false;
        while (!buffer.exhausted()) {
            byte b3 = buffer.getByte(0L);
            if (b3 == 44) {
                buffer.readByte();
                z2 = true;
            } else {
                if (b3 != 32 && b3 != 9) {
                    break;
                }
                buffer.readByte();
            }
        }
        return z2;
    }
}
