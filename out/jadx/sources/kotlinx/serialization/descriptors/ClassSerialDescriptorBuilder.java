package kotlinx.serialization.descriptors;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b#\u0010\u0017R&\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b \u0010\u0017R \u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010\u0015\u001a\u0004\b&\u0010\u0017¨\u0006("}, m150671d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "", "serialName", "<init>", "(Ljava/lang/String;)V", "elementName", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "", "annotations", "", "isOptional", "", "a", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/util/List;Z)V", "Ljava/lang/String;", "getSerialName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "getAnnotations$annotations", "()V", "", "f", "elementNames", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Set;", "uniqueNames", "e", "elementDescriptors", "elementAnnotations", "g", "elementOptionality", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ClassSerialDescriptorBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List annotations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List elementNames;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Set uniqueNames;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List elementDescriptors;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List elementAnnotations;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List elementOptionality;

    public ClassSerialDescriptorBuilder(String serialName) {
        Intrinsics.m151744j(serialName, "serialName");
        this.serialName = serialName;
        this.annotations = CollectionsKt.m151042n();
        this.elementNames = new ArrayList();
        this.uniqueNames = new HashSet();
        this.elementDescriptors = new ArrayList();
        this.elementAnnotations = new ArrayList();
        this.elementOptionality = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m159924b(ClassSerialDescriptorBuilder classSerialDescriptorBuilder, String str, SerialDescriptor serialDescriptor, List list, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            list = CollectionsKt.m151042n();
        }
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        classSerialDescriptorBuilder.m159925a(str, serialDescriptor, list, z2);
    }

    /* JADX INFO: renamed from: a */
    public final void m159925a(String elementName, SerialDescriptor descriptor, List annotations, boolean isOptional) {
        Intrinsics.m151744j(elementName, "elementName");
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(annotations, "annotations");
        if (this.uniqueNames.add(elementName)) {
            this.elementNames.add(elementName);
            this.elementDescriptors.add(descriptor);
            this.elementAnnotations.add(annotations);
            this.elementOptionality.add(Boolean.valueOf(isOptional));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.serialName).toString());
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getAnnotations() {
        return this.annotations;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getElementAnnotations() {
        return this.elementAnnotations;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getElementDescriptors() {
        return this.elementDescriptors;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getElementNames() {
        return this.elementNames;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getElementOptionality() {
        return this.elementOptionality;
    }

    /* JADX INFO: renamed from: h */
    public final void m159931h(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.annotations = list;
    }
}
