package org.jetbrains.compose.resources.vector.xmldom;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lorg/jetbrains/compose/resources/vector/xmldom/ElementImpl;", "Lorg/jetbrains/compose/resources/vector/xmldom/NodeImpl;", "Lorg/jetbrains/compose/resources/vector/xmldom/Element;", "Lorg/w3c/dom/Element;", "element", "<init>", "(Lorg/w3c/dom/Element;)V", "", "nameSpaceURI", "localName", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "name", "a", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/w3c/dom/Element;", "getElement", "()Lorg/w3c/dom/Element;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ElementImpl extends NodeImpl implements Element {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final org.w3c.dom.Element element;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementImpl(org.w3c.dom.Element element) {
        super(element);
        Intrinsics.m151744j(element, "element");
        this.element = element;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Element
    /* JADX INFO: renamed from: a */
    public String mo163799a(String name) {
        Intrinsics.m151744j(name, "name");
        String attribute = this.element.getAttribute(name);
        Intrinsics.m151743i(attribute, "getAttribute(...)");
        return attribute;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Element
    /* JADX INFO: renamed from: c */
    public String mo163800c(String nameSpaceURI, String localName) {
        Intrinsics.m151744j(nameSpaceURI, "nameSpaceURI");
        Intrinsics.m151744j(localName, "localName");
        String attributeNS = this.element.getAttributeNS(nameSpaceURI, localName);
        Intrinsics.m151743i(attributeNS, "getAttributeNS(...)");
        return attributeNS;
    }
}
