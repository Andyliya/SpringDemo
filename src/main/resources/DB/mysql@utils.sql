#刷ID
SET @new_id = 0;
UPDATE demo.tb_hotel SET id = (@new_id := @new_id + 1) WHERE id >= 1 ORDER BY id;
