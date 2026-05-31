package bogdan.deceased_expansion.mixins;

import com.bawnorton.mixinsquared.api.MixinCanceller;

import java.util.List;

public class DeceasedMixinCanceller implements MixinCanceller {
    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return false;
    }
}
