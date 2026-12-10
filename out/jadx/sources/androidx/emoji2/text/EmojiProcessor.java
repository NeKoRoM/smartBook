package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@AnyThread
@RequiresApi
@RestrictTo
final class EmojiProcessor {

    /* JADX INFO: renamed from: a */
    private final EmojiCompat.SpanFactory f37360a;

    /* JADX INFO: renamed from: b */
    private final MetadataRepo f37361b;

    /* JADX INFO: renamed from: c */
    private EmojiCompat.GlyphChecker f37362c;

    /* JADX INFO: renamed from: d */
    private final boolean f37363d;

    /* JADX INFO: renamed from: e */
    private final int[] f37364e;

    @RequiresApi
    private static final class CodepointIndexFinder {
        /* JADX INFO: renamed from: a */
        static int m30470a(CharSequence charSequence, int i3, int i4) {
            int length = charSequence.length();
            if (i3 < 0 || length < i3 || i4 < 0) {
                return -1;
            }
            while (true) {
                boolean z2 = false;
                while (i4 != 0) {
                    i3--;
                    if (i3 < 0) {
                        return z2 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i3);
                    if (z2) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i4--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i4--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z2 = true;
                    }
                }
                return i3;
            }
        }

        /* JADX INFO: renamed from: b */
        static int m30471b(CharSequence charSequence, int i3, int i4) {
            int length = charSequence.length();
            if (i3 < 0 || length < i3 || i4 < 0) {
                return -1;
            }
            while (true) {
                boolean z2 = false;
                while (i4 != 0) {
                    if (i3 >= length) {
                        if (z2) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i3);
                    if (z2) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i4--;
                        i3++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i4--;
                        i3++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i3++;
                        z2 = true;
                    }
                }
                return i3;
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class EmojiProcessAddSpanCallback implements EmojiProcessCallback<UnprecomputeTextOnModificationSpannable> {

        /* JADX INFO: renamed from: a */
        public UnprecomputeTextOnModificationSpannable f37365a;

        /* JADX INFO: renamed from: b */
        private final EmojiCompat.SpanFactory f37366b;

        EmojiProcessAddSpanCallback(UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable, EmojiCompat.SpanFactory spanFactory) {
            this.f37365a = unprecomputeTextOnModificationSpannable;
            this.f37366b = spanFactory;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: b */
        public boolean mo30473b(CharSequence charSequence, int i3, int i4, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (typefaceEmojiRasterizer.m30540k()) {
                return true;
            }
            if (this.f37365a == null) {
                this.f37365a = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f37365a.setSpan(this.f37366b.mo30448a(typefaceEmojiRasterizer), i3, i4, 33);
            return true;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public UnprecomputeTextOnModificationSpannable mo30472a() {
            return this.f37365a;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private interface EmojiProcessCallback<T> {
        /* JADX INFO: renamed from: a */
        Object mo30472a();

        /* JADX INFO: renamed from: b */
        boolean mo30473b(CharSequence charSequence, int i3, int i4, TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class EmojiProcessLookupCallback implements EmojiProcessCallback<EmojiProcessLookupCallback> {

        /* JADX INFO: renamed from: a */
        private final int f37367a;

        /* JADX INFO: renamed from: b */
        public int f37368b = -1;

        /* JADX INFO: renamed from: c */
        public int f37369c = -1;

        EmojiProcessLookupCallback(int i3) {
            this.f37367a = i3;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: b */
        public boolean mo30473b(CharSequence charSequence, int i3, int i4, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            int i5 = this.f37367a;
            if (i3 > i5 || i5 >= i4) {
                return i4 <= i5;
            }
            this.f37368b = i3;
            this.f37369c = i4;
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EmojiProcessLookupCallback mo30472a() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class MarkExclusionCallback implements EmojiProcessCallback<MarkExclusionCallback> {

        /* JADX INFO: renamed from: a */
        private final String f37370a;

        MarkExclusionCallback(String str) {
            this.f37370a = str;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: b */
        public boolean mo30473b(CharSequence charSequence, int i3, int i4, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i3, i4), this.f37370a)) {
                return true;
            }
            typefaceEmojiRasterizer.m30541l(true);
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public MarkExclusionCallback mo30472a() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ProcessorSm {

        /* JADX INFO: renamed from: a */
        private int f37371a = 1;

        /* JADX INFO: renamed from: b */
        private final MetadataRepo.Node f37372b;

        /* JADX INFO: renamed from: c */
        private MetadataRepo.Node f37373c;

        /* JADX INFO: renamed from: d */
        private MetadataRepo.Node f37374d;

        /* JADX INFO: renamed from: e */
        private int f37375e;

        /* JADX INFO: renamed from: f */
        private int f37376f;

        /* JADX INFO: renamed from: g */
        private final boolean f37377g;

        /* JADX INFO: renamed from: h */
        private final int[] f37378h;

        ProcessorSm(MetadataRepo.Node node, boolean z2, int[] iArr) {
            this.f37372b = node;
            this.f37373c = node;
            this.f37377g = z2;
            this.f37378h = iArr;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m30477d(int i3) {
            return i3 == 65039;
        }

        /* JADX INFO: renamed from: f */
        private static boolean m30478f(int i3) {
            return i3 == 65038;
        }

        /* JADX INFO: renamed from: g */
        private int m30479g() {
            this.f37371a = 1;
            this.f37373c = this.f37372b;
            this.f37376f = 0;
            return 1;
        }

        /* JADX INFO: renamed from: h */
        private boolean m30480h() {
            if (this.f37373c.m30516b().m30539j() || m30477d(this.f37375e)) {
                return true;
            }
            if (this.f37377g) {
                if (this.f37378h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f37378h, this.f37373c.m30516b().m30532b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        int m30481a(int i3) {
            MetadataRepo.Node nodeM30515a = this.f37373c.m30515a(i3);
            int iM30479g = 2;
            if (this.f37371a != 2) {
                if (nodeM30515a == null) {
                    iM30479g = m30479g();
                } else {
                    this.f37371a = 2;
                    this.f37373c = nodeM30515a;
                    this.f37376f = 1;
                }
            } else if (nodeM30515a != null) {
                this.f37373c = nodeM30515a;
                this.f37376f++;
            } else if (m30478f(i3)) {
                iM30479g = m30479g();
            } else if (!m30477d(i3)) {
                if (this.f37373c.m30516b() != null) {
                    iM30479g = 3;
                    if (this.f37376f != 1 || m30480h()) {
                        this.f37374d = this.f37373c;
                        m30479g();
                    } else {
                        iM30479g = m30479g();
                    }
                } else {
                    iM30479g = m30479g();
                }
            }
            this.f37375e = i3;
            return iM30479g;
        }

        /* JADX INFO: renamed from: b */
        TypefaceEmojiRasterizer m30482b() {
            return this.f37373c.m30516b();
        }

        /* JADX INFO: renamed from: c */
        TypefaceEmojiRasterizer m30483c() {
            return this.f37374d.m30516b();
        }

        /* JADX INFO: renamed from: e */
        boolean m30484e() {
            return this.f37371a == 2 && this.f37373c.m30516b() != null && (this.f37376f > 1 || m30480h());
        }
    }

    EmojiProcessor(MetadataRepo metadataRepo, EmojiCompat.SpanFactory spanFactory, EmojiCompat.GlyphChecker glyphChecker, boolean z2, int[] iArr, Set set) {
        this.f37360a = spanFactory;
        this.f37361b = metadataRepo;
        this.f37362c = glyphChecker;
        this.f37363d = z2;
        this.f37364e = iArr;
        m30465i(set);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m30459a(Editable editable, KeyEvent keyEvent, boolean z2) {
        EmojiSpan[] emojiSpanArr;
        if (m30464h(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m30463g(selectionStart, selectionEnd) && (emojiSpanArr = (EmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
            for (EmojiSpan emojiSpan : emojiSpanArr) {
                int spanStart = editable.getSpanStart(emojiSpan);
                int spanEnd = editable.getSpanEnd(emojiSpan);
                if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    static boolean m30460d(InputConnection inputConnection, Editable editable, int i3, int i4, boolean z2) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i3 >= 0 && i4 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m30463g(selectionStart, selectionEnd)) {
                return false;
            }
            if (z2) {
                iMax = CodepointIndexFinder.m30470a(editable, selectionStart, Math.max(i3, 0));
                iMin = CodepointIndexFinder.m30471b(editable, selectionEnd, Math.max(i4, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i3, 0);
                iMin = Math.min(selectionEnd + i4, editable.length());
            }
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) editable.getSpans(iMax, iMin, EmojiSpan.class);
            if (emojiSpanArr != null && emojiSpanArr.length > 0) {
                for (EmojiSpan emojiSpan : emojiSpanArr) {
                    int spanStart = editable.getSpanStart(emojiSpan);
                    int spanEnd = editable.getSpanEnd(emojiSpan);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    static boolean m30461e(Editable editable, int i3, KeyEvent keyEvent) {
        boolean zM30459a;
        if (i3 != 67) {
            zM30459a = i3 != 112 ? false : m30459a(editable, keyEvent, true);
        } else {
            zM30459a = m30459a(editable, keyEvent, false);
        }
        if (!zM30459a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m30462f(CharSequence charSequence, int i3, int i4, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if (typefaceEmojiRasterizer.m30534d() == 0) {
            typefaceEmojiRasterizer.m30542m(this.f37362c.mo30413a(charSequence, i3, i4, typefaceEmojiRasterizer.m30537h()));
        }
        return typefaceEmojiRasterizer.m30534d() == 2;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m30463g(int i3, int i4) {
        return i3 == -1 || i4 == -1 || i3 != i4;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m30464h(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: i */
    private void m30465i(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m30466k(str, 0, str.length(), 1, true, new MarkExclusionCallback(str));
        }
    }

    /* JADX INFO: renamed from: k */
    private Object m30466k(CharSequence charSequence, int i3, int i4, int i5, boolean z2, EmojiProcessCallback emojiProcessCallback) {
        int iCharCount;
        ProcessorSm processorSm = new ProcessorSm(this.f37361b.m30512f(), this.f37363d, this.f37364e);
        int iCodePointAt = Character.codePointAt(charSequence, i3);
        int i6 = 0;
        boolean zMo30473b = true;
        loop0: while (true) {
            iCharCount = i3;
            while (true) {
                if (i3 >= i4 || i6 >= i5 || !zMo30473b) {
                    break loop0;
                }
                int iM30481a = processorSm.m30481a(iCodePointAt);
                if (iM30481a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i4) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i3 = iCharCount;
                } else if (iM30481a == 2) {
                    i3 += Character.charCount(iCodePointAt);
                    if (i3 < i4) {
                        iCodePointAt = Character.codePointAt(charSequence, i3);
                    }
                } else if (iM30481a != 3) {
                }
            }
            if (z2 || !m30462f(charSequence, iCharCount, i3, processorSm.m30483c())) {
                zMo30473b = emojiProcessCallback.mo30473b(charSequence, iCharCount, i3, processorSm.m30483c());
                i6++;
            }
        }
        if (processorSm.m30484e() && i6 < i5 && zMo30473b && (z2 || !m30462f(charSequence, iCharCount, i3, processorSm.m30482b()))) {
            emojiProcessCallback.mo30473b(charSequence, iCharCount, i3, processorSm.m30482b());
        }
        return emojiProcessCallback.mo30472a();
    }

    /* JADX INFO: renamed from: b */
    int m30467b(CharSequence charSequence, int i3) {
        if (i3 < 0 || i3 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spanned.getSpans(i3, i3 + 1, EmojiSpan.class);
            if (emojiSpanArr.length > 0) {
                return spanned.getSpanEnd(emojiSpanArr[0]);
            }
        }
        return ((EmojiProcessLookupCallback) m30466k(charSequence, Math.max(0, i3 - 16), Math.min(charSequence.length(), i3 + 16), Integer.MAX_VALUE, true, new EmojiProcessLookupCallback(i3))).f37369c;
    }

    /* JADX INFO: renamed from: c */
    int m30468c(CharSequence charSequence, int i3) {
        if (i3 < 0 || i3 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spanned.getSpans(i3, i3 + 1, EmojiSpan.class);
            if (emojiSpanArr.length > 0) {
                return spanned.getSpanStart(emojiSpanArr[0]);
            }
        }
        return ((EmojiProcessLookupCallback) m30466k(charSequence, Math.max(0, i3 - 16), Math.min(charSequence.length(), i3 + 16), Integer.MAX_VALUE, true, new EmojiProcessLookupCallback(i3))).f37368b;
    }

    /* JADX INFO: renamed from: j */
    CharSequence m30469j(CharSequence charSequence, int i3, int i4, int i5, boolean z2) {
        UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable;
        EmojiSpan[] emojiSpanArr;
        boolean z3 = charSequence instanceof SpannableBuilder;
        if (z3) {
            ((SpannableBuilder) charSequence).m30525a();
        }
        if (!z3) {
            try {
                unprecomputeTextOnModificationSpannable = charSequence instanceof Spannable ? new UnprecomputeTextOnModificationSpannable((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i3 + (-1), i4 + 1, EmojiSpan.class) > i4) ? null : new UnprecomputeTextOnModificationSpannable(charSequence);
            } finally {
                if (z3) {
                    ((SpannableBuilder) charSequence).m30526d();
                }
            }
        }
        if (unprecomputeTextOnModificationSpannable != null && (emojiSpanArr = (EmojiSpan[]) unprecomputeTextOnModificationSpannable.getSpans(i3, i4, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
            for (EmojiSpan emojiSpan : emojiSpanArr) {
                int spanStart = unprecomputeTextOnModificationSpannable.getSpanStart(emojiSpan);
                int spanEnd = unprecomputeTextOnModificationSpannable.getSpanEnd(emojiSpan);
                if (spanStart != i4) {
                    unprecomputeTextOnModificationSpannable.removeSpan(emojiSpan);
                }
                i3 = Math.min(spanStart, i3);
                i4 = Math.max(spanEnd, i4);
            }
        }
        int i6 = i4;
        if (i3 != i6 && i3 < charSequence.length()) {
            if (i5 != Integer.MAX_VALUE && unprecomputeTextOnModificationSpannable != null) {
                i5 -= ((EmojiSpan[]) unprecomputeTextOnModificationSpannable.getSpans(0, unprecomputeTextOnModificationSpannable.length(), EmojiSpan.class)).length;
            }
            UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = (UnprecomputeTextOnModificationSpannable) m30466k(charSequence, i3, i6, i5, z2, new EmojiProcessAddSpanCallback(unprecomputeTextOnModificationSpannable, this.f37360a));
            return unprecomputeTextOnModificationSpannable2 != null ? unprecomputeTextOnModificationSpannable2.m30548b() : charSequence;
        }
        return charSequence;
    }
}
