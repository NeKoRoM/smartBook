package p416o;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC25372a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m161934a(CharSequence charSequence, CharSequence[] charSequenceArr) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i3 = 1; i3 < charSequenceArr.length; i3++) {
                sb.append(charSequence);
                sb.append(charSequenceArr[i3]);
            }
        }
        return sb.toString();
    }
}
