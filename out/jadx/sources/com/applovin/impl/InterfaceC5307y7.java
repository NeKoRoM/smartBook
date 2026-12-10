package com.applovin.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.y7 */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC5307y7 {

    /* JADX INFO: renamed from: com.applovin.impl.y7$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final byte[] f60628a;

        /* JADX INFO: renamed from: b */
        private final String f60629b;

        /* JADX INFO: renamed from: c */
        private final int f60630c;

        public a(byte[] bArr, String str, int i3) {
            this.f60628a = bArr;
            this.f60629b = str;
            this.f60630c = i3;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m54120a() {
            return this.f60628a;
        }

        /* JADX INFO: renamed from: b */
        public String m54121b() {
            return this.f60629b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.y7$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo53743a(InterfaceC5307y7 interfaceC5307y7, byte[] bArr, int i3, int i4, byte[] bArr2);
    }

    /* JADX INFO: renamed from: com.applovin.impl.y7$c */
    /* JADX INFO: loaded from: classes10.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC5307y7 mo48879a(UUID uuid);
    }

    /* JADX INFO: renamed from: com.applovin.impl.y7$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final byte[] f60631a;

        /* JADX INFO: renamed from: b */
        private final String f60632b;

        public d(byte[] bArr, String str) {
            this.f60631a = bArr;
            this.f60632b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m54122a() {
            return this.f60631a;
        }

        /* JADX INFO: renamed from: b */
        public String m54123b() {
            return this.f60632b;
        }
    }

    /* JADX INFO: renamed from: a */
    a mo47778a(byte[] bArr, List list, int i3, HashMap map);

    /* JADX INFO: renamed from: a */
    void mo47779a();

    /* JADX INFO: renamed from: a */
    void mo47780a(b bVar);

    /* JADX INFO: renamed from: a */
    void mo47781a(byte[] bArr);

    /* JADX INFO: renamed from: a */
    void mo47782a(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: a */
    boolean mo47783a(byte[] bArr, String str);

    /* JADX INFO: renamed from: b */
    d mo47784b();

    /* JADX INFO: renamed from: b */
    Map mo47785b(byte[] bArr);

    /* JADX INFO: renamed from: b */
    byte[] mo47786b(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: c */
    int mo47787c();

    /* JADX INFO: renamed from: c */
    void mo47788c(byte[] bArr);

    /* JADX INFO: renamed from: d */
    InterfaceC5304y4 mo47789d(byte[] bArr);

    /* JADX INFO: renamed from: d */
    byte[] mo47790d();
}
