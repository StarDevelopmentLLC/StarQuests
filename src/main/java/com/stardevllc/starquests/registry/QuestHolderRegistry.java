package com.stardevllc.starquests.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.starlib.objects.key.Keys;
import com.stardevllc.starquests.holder.QuestHolder;

public class QuestHolderRegistry extends HashRegistry<QuestHolder<?>> {
    public QuestHolderRegistry() {
        super(Keys.of("holders"), "Holders");
    }
}
