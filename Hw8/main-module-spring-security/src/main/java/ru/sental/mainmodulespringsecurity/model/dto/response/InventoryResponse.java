package ru.sental.mainmodulespringsecurity.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringsecurity.model.constant.ItemType;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponse {

    private long inventoryId;

    private long itemId;

    private String itemName;

    private ItemType itemType;

}
