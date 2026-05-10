INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'DELL-001', NOW(), 'AVAILABLE', 'Dell Latitude Laptop', 'SN123456789', '123 Tech Park, Bangalore', 'Dell Technologies');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'DELL-002', NOW(), 'AVAILABLE', 'Dell Latitude Laptop', 'SN123456790', '123 Tech Park, Bangalore', 'Dell Technologies');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'DELL-003', NOW(), 'AVAILABLE', 'Dell Latitude Laptop', 'SN123456781', '123 Tech Park, Bangalore', 'Dell Technologies');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'DELL-004', NOW(), 'AVAILABLE', 'Dell Latitude Laptop', 'SN123456782', '123 Tech Park, Bangalore', 'Dell Technologies');

INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'NOKIANW-001', NOW(), 'AVAILABLE', 'NOKIA-NETWORK-ELEMENT', 'NE-BLR-G-001', 'NOKIA Tech Park, Bangalore', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'NOKIANW-002', NOW(), 'AVAILABLE', 'NOKIA-NETWORK-ELEMENT', 'NE-BLR-G-002', 'NOKIA Tech Park, Bangalore', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'NOKIANW-003', NOW(), 'AVAILABLE', 'NOKIA-NETWORK-ELEMENT', 'NE-BLR-G-003', 'NOKIA Tech Park, Bangalore', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'NOKIANW-004', NOW(), 'AVAILABLE', 'NOKIA-NETWORK-ELEMENT', 'NE-BLR-G-004', 'NOKIA Tech Park, Bangalore', 'NOKIA');

INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'CISCO RT-001', NOW(), 'AVAILABLE', 'CISCO ROUTER', 'RTR-CISC0-BLR-001', 'CISCO Tech Park, Bangalore', 'CISCO');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'CISCO RT-002', NOW(), 'AVAILABLE', 'CISCO ROUTER', 'RTR-CISC0-BLR-002', 'CISCO Tech Park, Bangalore', 'CISCO');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'CISCO RT-003', NOW(), 'AVAILABLE', 'CISCO ROUTER', 'RTR-CISC0-BLR-003', 'CISCO Tech Park, Bangalore', 'CISCO');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'CISCO RT-004', NOW(), 'AVAILABLE', 'CISCO ROUTER', 'RTR-CISC0-BLR-004', 'CISCO Tech Park, Bangalore', 'CISCO');

INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SAM HS-001', NOW(), 'AVAILABLE', 'SAMSUNG HANDSET', 'DEVICE-SAMSUNG-001', 'SAMSUNG Tech Park, Bangalore', 'SAMSUNG');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SAM HS-002', NOW(), 'AVAILABLE', 'SAMSUNG HANDSET', 'DEVICE-SAMSUNG-002', 'SAMSUNG Tech Park, Bangalore', 'SAMSUNG');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SAM HS-003', NOW(), 'AVAILABLE', 'SAMSUNG HANDSET', 'DEVICE-SAMSUNG-003', 'SAMSUNG Tech Park, Bangalore', 'SAMSUNG');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SAM HS-004', NOW(), 'AVAILABLE', 'SAMSUNG HANDSET', 'DEVICE-SAMSUNG-004', 'SAMSUNG Tech Park, Bangalore', 'SAMSUNG');

INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SWT NE-001', NOW(), 'AVAILABLE', 'SWITCH NETWORK ELEMENT', 'SWT-METRO-HYD-001', 'Metro Switch Park, Hyderabad', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SWT NE-002', NOW(), 'AVAILABLE', 'SWITCH NETWORK ELEMENT', 'SWT-METRO-HYD-002', 'Metro Switch Park, Hyderabad', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SWT NE-003', NOW(), 'AVAILABLE', 'SWITCH NETWORK ELEMENT', 'SWT-METRO-HYD-003', 'Metro Switch Park, Hyderabad', 'NOKIA');
INSERT INTO inventory_details (currentBookingId, inventoryId, lastUpdated, status, inventoryName, serailNumber, siteAddress, vendor
) VALUES (NULL, 'SWT NE-004', NOW(), 'AVAILABLE', 'SWITCH NETWORK ELEMENT', 'SWT-METRO-HYD-004', 'Metro Switch Park, Hyderabad', 'NOKIA');






INSERT INTO seat_inventory (theaterId, sho wId, seatNumber, screenId, status, currentBookingId, lastUpdated) VALUES
-- 🎬 Screen 1: Avengers Endgame (Evening Show)
('THEATER_PVR_001', 'SHOW_101', 'A1', 'SCREEN_1', 'AVAILABLE', NULL, NOW()),
