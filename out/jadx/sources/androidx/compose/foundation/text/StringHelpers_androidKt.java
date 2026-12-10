package androidx.compose.foundation.text;

import androidx.emoji2.text.EmojiCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"", "", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;I)I", "a", "Landroidx/emoji2/text/EmojiCompat;", "c", "()Landroidx/emoji2/text/EmojiCompat;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringHelpers_androidKt {
    /* JADX INFO: renamed from: a */
    public static final int m7224a(String str, int i3) {
        EmojiCompat emojiCompatM7226c = m7226c();
        Integer num = null;
        if (emojiCompatM7226c != null) {
            Integer numValueOf = Integer.valueOf(emojiCompatM7226c.m30423d(str, i3));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i3);
    }

    /* JADX INFO: renamed from: b */
    public static final int m7225b(String str, int i3) {
        EmojiCompat emojiCompatM7226c = m7226c();
        Integer num = null;
        if (emojiCompatM7226c != null) {
            Integer numValueOf = Integer.valueOf(emojiCompatM7226c.m30425f(str, Math.max(0, i3 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i3);
    }

    /* JADX INFO: renamed from: c */
    private static final EmojiCompat m7226c() {
        if (!EmojiCompat.m30420k()) {
            return null;
        }
        EmojiCompat emojiCompatM30416c = EmojiCompat.m30416c();
        if (emojiCompatM30416c.m30426g() == 1) {
            return emojiCompatM30416c;
        }
        return null;
    }
}
