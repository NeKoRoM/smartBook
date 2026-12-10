package androidx.core.text;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class TextDirectionHeuristicsCompat {

    /* JADX INFO: renamed from: a */
    public static final TextDirectionHeuristicCompat f35807a = new TextDirectionHeuristicInternal(null, false);

    /* JADX INFO: renamed from: b */
    public static final TextDirectionHeuristicCompat f35808b = new TextDirectionHeuristicInternal(null, true);

    /* JADX INFO: renamed from: c */
    public static final TextDirectionHeuristicCompat f35809c;

    /* JADX INFO: renamed from: d */
    public static final TextDirectionHeuristicCompat f35810d;

    /* JADX INFO: renamed from: e */
    public static final TextDirectionHeuristicCompat f35811e;

    /* JADX INFO: renamed from: f */
    public static final TextDirectionHeuristicCompat f35812f;

    /* JADX INFO: loaded from: classes13.dex */
    private static class AnyStrong implements TextDirectionAlgorithm {

        /* JADX INFO: renamed from: b */
        static final AnyStrong f35813b = new AnyStrong(true);

        /* JADX INFO: renamed from: a */
        private final boolean f35814a;

        private AnyStrong(boolean z2) {
            this.f35814a = z2;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        /* JADX INFO: renamed from: a */
        public int mo27602a(CharSequence charSequence, int i3, int i4) {
            int i5 = i4 + i3;
            boolean z2 = false;
            while (i3 < i5) {
                int iM27600a = TextDirectionHeuristicsCompat.m27600a(Character.getDirectionality(charSequence.charAt(i3)));
                if (iM27600a != 0) {
                    if (iM27600a != 1) {
                        continue;
                    } else if (!this.f35814a) {
                        return 1;
                    }
                    i3++;
                } else if (this.f35814a) {
                    return 0;
                }
                z2 = true;
                i3++;
            }
            if (z2) {
                return this.f35814a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class FirstStrong implements TextDirectionAlgorithm {

        /* JADX INFO: renamed from: a */
        static final FirstStrong f35815a = new FirstStrong();

        private FirstStrong() {
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        /* JADX INFO: renamed from: a */
        public int mo27602a(CharSequence charSequence, int i3, int i4) {
            int i5 = i4 + i3;
            int iM27601b = 2;
            while (i3 < i5 && iM27601b == 2) {
                iM27601b = TextDirectionHeuristicsCompat.m27601b(Character.getDirectionality(charSequence.charAt(i3)));
                i3++;
            }
            return iM27601b;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private interface TextDirectionAlgorithm {
        /* JADX INFO: renamed from: a */
        int mo27602a(CharSequence charSequence, int i3, int i4);
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class TextDirectionHeuristicImpl implements TextDirectionHeuristicCompat {

        /* JADX INFO: renamed from: a */
        private final TextDirectionAlgorithm f35816a;

        TextDirectionHeuristicImpl(TextDirectionAlgorithm textDirectionAlgorithm) {
            this.f35816a = textDirectionAlgorithm;
        }

        /* JADX INFO: renamed from: c */
        private boolean m27603c(CharSequence charSequence, int i3, int i4) {
            int iMo27602a = this.f35816a.mo27602a(charSequence, i3, i4);
            if (iMo27602a == 0) {
                return true;
            }
            if (iMo27602a != 1) {
                return mo27604b();
            }
            return false;
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        /* JADX INFO: renamed from: a */
        public boolean mo27599a(CharSequence charSequence, int i3, int i4) {
            if (charSequence == null || i3 < 0 || i4 < 0 || charSequence.length() - i4 < i3) {
                throw new IllegalArgumentException();
            }
            return this.f35816a == null ? mo27604b() : m27603c(charSequence, i3, i4);
        }

        /* JADX INFO: renamed from: b */
        protected abstract boolean mo27604b();
    }

    private static class TextDirectionHeuristicInternal extends TextDirectionHeuristicImpl {

        /* JADX INFO: renamed from: b */
        private final boolean f35817b;

        TextDirectionHeuristicInternal(TextDirectionAlgorithm textDirectionAlgorithm, boolean z2) {
            super(textDirectionAlgorithm);
            this.f35817b = z2;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        /* JADX INFO: renamed from: b */
        protected boolean mo27604b() {
            return this.f35817b;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class TextDirectionHeuristicLocale extends TextDirectionHeuristicImpl {

        /* JADX INFO: renamed from: b */
        static final TextDirectionHeuristicLocale f35818b = new TextDirectionHeuristicLocale();

        TextDirectionHeuristicLocale() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        /* JADX INFO: renamed from: b */
        protected boolean mo27604b() {
            return TextUtilsCompat.m27605a(Locale.getDefault()) == 1;
        }
    }

    static {
        FirstStrong firstStrong = FirstStrong.f35815a;
        f35809c = new TextDirectionHeuristicInternal(firstStrong, false);
        f35810d = new TextDirectionHeuristicInternal(firstStrong, true);
        f35811e = new TextDirectionHeuristicInternal(AnyStrong.f35813b, false);
        f35812f = TextDirectionHeuristicLocale.f35818b;
    }

    /* JADX INFO: renamed from: a */
    static int m27600a(int i3) {
        if (i3 != 0) {
            return (i3 == 1 || i3 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    static int m27601b(int i3) {
        if (i3 != 0) {
            if (i3 == 1 || i3 == 2) {
                return 0;
            }
            switch (i3) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
