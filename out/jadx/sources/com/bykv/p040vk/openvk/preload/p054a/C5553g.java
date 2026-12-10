package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5514a;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5535d;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5529n;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C5553g {

    /* JADX INFO: renamed from: h */
    public String f62627h;

    /* JADX INFO: renamed from: a */
    public C5535d f62620a = C5535d.f62496a;

    /* JADX INFO: renamed from: b */
    public EnumC5565s f62621b = EnumC5565s.DEFAULT;

    /* JADX INFO: renamed from: c */
    public InterfaceC5551e f62622c = EnumC5546d.IDENTITY;

    /* JADX INFO: renamed from: d */
    public final Map<Type, InterfaceC5554h<?>> f62623d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC5567u> f62624e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC5567u> f62625f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public boolean f62626g = false;

    /* JADX INFO: renamed from: i */
    public int f62628i = 2;

    /* JADX INFO: renamed from: j */
    public int f62629j = 2;

    /* JADX INFO: renamed from: k */
    public boolean f62630k = false;

    /* JADX INFO: renamed from: l */
    public boolean f62631l = false;

    /* JADX INFO: renamed from: m */
    public boolean f62632m = true;

    /* JADX INFO: renamed from: n */
    public boolean f62633n = false;

    /* JADX INFO: renamed from: o */
    public boolean f62634o = false;

    /* JADX INFO: renamed from: p */
    public boolean f62635p = false;

    /* JADX INFO: renamed from: a */
    public final C5553g m55955a(Type type, Object obj) {
        C5514a.m55787a(true);
        this.f62624e.add(C5529n.m55837a(C5545a.m55909a(type), (AbstractC5566t) obj));
        return this;
    }
}
