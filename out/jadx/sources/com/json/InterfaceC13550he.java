package com.json;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.he */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13550he {

    /* JADX INFO: renamed from: com.ironsource.he$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final ArrayList<C13657kb> f100560a;

        /* JADX INFO: renamed from: b */
        private boolean f100561b;

        /* JADX INFO: renamed from: c */
        private int f100562c;

        /* JADX INFO: renamed from: d */
        private Exception f100563d;

        public a(ArrayList<C13657kb> arrayList) {
            this.f100561b = false;
            this.f100562c = -1;
            this.f100560a = arrayList;
        }

        a(ArrayList<C13657kb> arrayList, int i3, boolean z2, Exception exc) {
            this.f100560a = arrayList;
            this.f100561b = z2;
            this.f100563d = exc;
            this.f100562c = i3;
        }

        /* JADX INFO: renamed from: a */
        public a m95154a(int i3) {
            return new a(this.f100560a, i3, this.f100561b, this.f100563d);
        }

        /* JADX INFO: renamed from: a */
        public a m95155a(Exception exc) {
            return new a(this.f100560a, this.f100562c, this.f100561b, exc);
        }

        /* JADX INFO: renamed from: a */
        public a m95156a(boolean z2) {
            return new a(this.f100560a, this.f100562c, z2, this.f100563d);
        }

        /* JADX INFO: renamed from: a */
        public String m95157a() {
            if (this.f100561b) {
                return "";
            }
            return "rc=" + this.f100562c + ", ex=" + this.f100563d;
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<C13657kb> m95158b() {
            return this.f100560a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m95159c() {
            return this.f100561b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.f100561b + ", responseCode=" + this.f100562c + ", exception=" + this.f100563d + '}';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo95153a(a aVar);
}
