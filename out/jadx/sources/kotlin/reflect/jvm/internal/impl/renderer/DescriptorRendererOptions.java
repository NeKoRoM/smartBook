package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public interface DescriptorRendererOptions {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static boolean m156239a(DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.mo156180d().m156041b();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m156240b(DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.mo156180d().m156042c();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo156174a(ParameterNameRenderingPolicy parameterNameRenderingPolicy);

    /* JADX INFO: renamed from: b */
    boolean mo156176b();

    /* JADX INFO: renamed from: c */
    Set mo156178c();

    /* JADX INFO: renamed from: d */
    AnnotationArgumentsRenderingPolicy mo156180d();

    /* JADX INFO: renamed from: e */
    void mo156182e(Set set);

    /* JADX INFO: renamed from: f */
    void mo156184f(Set set);

    /* JADX INFO: renamed from: g */
    void mo156186g(boolean z2);

    boolean getDebugMode();

    /* JADX INFO: renamed from: h */
    void mo156188h(boolean z2);

    /* JADX INFO: renamed from: i */
    void mo156190i(boolean z2);

    /* JADX INFO: renamed from: j */
    void mo156192j(boolean z2);

    /* JADX INFO: renamed from: k */
    void mo156194k(boolean z2);

    /* JADX INFO: renamed from: l */
    void mo156196l(boolean z2);

    /* JADX INFO: renamed from: m */
    void mo156198m(RenderingFormat renderingFormat);

    /* JADX INFO: renamed from: n */
    void mo156200n(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy);

    /* JADX INFO: renamed from: o */
    void mo156202o(ClassifierNamePolicy classifierNamePolicy);

    /* JADX INFO: renamed from: p */
    void mo156205p(boolean z2);

    void setDebugMode(boolean z2);
}
