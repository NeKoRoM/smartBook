package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9468dp<ModelType, StateType> {
    public final ModelType A02;
    public final StateType A03;
    public final String A04;
    public final String A05;
    public List<InterfaceC9470dr<ModelType, StateType>> A01 = null;
    public C9467do A00 = C9467do.A08;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dp != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C9468dp(ModelType model, StateType state, String str) {
        this.A02 = model;
        this.A03 = state;
        this.A05 = str;
        this.A04 = str;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dp != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dr != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final C9468dp<ModelType, StateType> A05(InterfaceC9470dr<ModelType, StateType> interfaceC9470dr) {
        if (this.A01 == null) {
            this.A01 = new ArrayList();
        }
        this.A01.add(interfaceC9470dr);
        return this;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dp != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public final C9467do<ModelType, StateType> A06() {
        return new C9467do<>(this);
    }
}
