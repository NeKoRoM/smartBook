package com.bykv.p040vk.openvk.preload.p062b;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.e */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC5575e {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.e$a */
    public static class a implements InterfaceC5575e {
        @Override // com.bykv.p040vk.openvk.preload.p062b.InterfaceC5575e
        /* JADX INFO: renamed from: a */
        public final <T> T mo55988a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    <T> T mo55988a(Class<T> cls);
}
