package com.bykv.p040vk.openvk.preload.geckox.model;

import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ComponentModel {

    @InterfaceC5510c(m55780a = "packages")
    private Map<String, List<UpdatePackage>> packages;

    @InterfaceC5510c(m55780a = "universal_strategies")
    private Map<String, C5651b> universalStrategies;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.model.ComponentModel$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class C5650a {

        /* JADX INFO: renamed from: a */
        @InterfaceC5510c(m55780a = "c")
        public String f62832a;

        /* JADX INFO: renamed from: b */
        @InterfaceC5510c(m55780a = "clean_type")
        public int f62833b;

        /* JADX INFO: renamed from: c */
        @InterfaceC5510c(m55780a = "version")
        public List<Long> f62834c;
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.model.ComponentModel$b */
    /* JADX INFO: loaded from: classes.dex */
    public static class C5651b {

        /* JADX INFO: renamed from: a */
        @InterfaceC5510c(m55780a = "specified_clean")
        public List<C5650a> f62835a;
    }

    public Map<String, List<UpdatePackage>> getPackages() {
        return this.packages;
    }

    public Map<String, C5651b> getUniversalStrategies() {
        return this.universalStrategies;
    }
}
