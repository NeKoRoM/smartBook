package org.jetbrains.compose.resources;

import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.vector.xmldom.Element;
import org.jetbrains.compose.resources.vector.xmldom.ElementImpl;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"", "Lorg/jetbrains/compose/resources/vector/xmldom/Element;", "a", "([B)Lorg/jetbrains/compose/resources/vector/xmldom/Element;", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ImageResources_jvmAndAndroidKt {
    /* JADX INFO: renamed from: a */
    public static final Element m163652a(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        org.w3c.dom.Element documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(bArr))).getDocumentElement();
        Intrinsics.m151743i(documentElement, "getDocumentElement(...)");
        return new ElementImpl(documentElement);
    }
}
