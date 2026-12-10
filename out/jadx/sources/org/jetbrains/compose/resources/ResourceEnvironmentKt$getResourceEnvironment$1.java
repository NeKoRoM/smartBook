package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class ResourceEnvironmentKt$getResourceEnvironment$1 extends FunctionReferenceImpl implements Function0<ResourceEnvironment> {

    /* JADX INFO: renamed from: b */
    public static final ResourceEnvironmentKt$getResourceEnvironment$1 f186138b = new ResourceEnvironmentKt$getResourceEnvironment$1();

    ResourceEnvironmentKt$getResourceEnvironment$1() {
        super(0, ResourceEnvironment_androidKt.class, "getSystemEnvironment", "getSystemEnvironment()Lorg/jetbrains/compose/resources/ResourceEnvironment;", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final ResourceEnvironment invoke() {
        return ResourceEnvironment_androidKt.m163680a();
    }
}
