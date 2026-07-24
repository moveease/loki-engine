-- Seeds the services table with MoveEase LLP's key services (from the official poster).
-- ON CONFLICT keeps this safe to re-run on every app restart.

INSERT INTO services (name, description, icon, display_order) VALUES
    ('Packing & Unpacking', 'Careful, professional packing with quality materials so your belongings travel safe and arrive exactly as they left.', 'box', 1),
    ('Loading & Unloading', 'Trained crews handle heavy lifting and careful loading so nothing gets damaged in transit.', 'truck-loading', 2),
    ('Logistics', 'End-to-end route planning and coordination for a smooth, on-time move every time.', 'route', 3),
    ('Rental Trucks', 'A range of well-maintained trucks sized to fit any home or office move.', 'truck', 4),
    ('Cargo Services', 'Secure cargo handling for bulk shipments, business relocations, and freight.', 'package', 5),
    ('Long Distance Moving', 'Interstate and long-haul moves handled with the same care as a move next door.', 'map', 6),
    ('Residential & Commercial', 'Home and office relocations of any size, tailored to your timeline and budget.', 'building', 7)
ON CONFLICT (name) DO NOTHING;
