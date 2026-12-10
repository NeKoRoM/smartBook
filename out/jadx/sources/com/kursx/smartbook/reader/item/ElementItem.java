package com.kursx.smartbook.reader.item;

import com.kursx.fb2.Tag;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/ElementItem;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/fb2/Tag;", "element", "<init>", "(Lcom/kursx/fb2/Tag;)V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kursx/fb2/Tag;", "getElement", "()Lcom/kursx/fb2/Tag;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ElementItem extends ReaderItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Tag element;

    public ElementItem(Tag element) {
        Intrinsics.m151744j(element, "element");
        this.element = element;
    }

    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: a */
    public String mo105584a() {
        String strMo99277a = this.element.mo99277a();
        return strMo99277a == null ? "" : strMo99277a;
    }

    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: b */
    public ReaderHolderType mo105585b() {
        return ReaderHolderType.Text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ElementItem) && Intrinsics.m151739e(this.element, ((ElementItem) other).element);
    }

    public int hashCode() {
        return this.element.hashCode();
    }

    public String toString() {
        return "ElementItem(element=" + this.element + ")";
    }
}
