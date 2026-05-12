<?php
require __DIR__ . '/db.php';

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
  // /tarefas.php?usuario_id=1&status=pendente&categoria_id=2
  $usuarioId = intval($_GET['usuario_id'] ?? 0);
  if ($usuarioId <= 0) { http_response_code(400); echo json_encode(['error'=>'usuario_id obrigatório']); exit; }

  $status = $_GET['status'] ?? null;
  $categoriaId = isset($_GET['categoria_id']) ? intval($_GET['categoria_id']) : null;

  $sql = "SELECT * FROM tarefas WHERE usuario_id = :uid";
  $params = ['uid' => $usuarioId];

  if ($status) { $sql .= " AND status = :status"; $params['status'] = $status; }
  if ($categoriaId) { $sql .= " AND categoria_id = :cid"; $params['cid'] = $categoriaId; }

  $sql .= " ORDER BY criado_em DESC";
  $st = $pdo->prepare($sql);
  $st->execute($params);
  echo json_encode($st->fetchAll());
  exit;
}

if ($method === 'POST') {
  $d = body_json();
  foreach (['titulo','usuario_id'] as $f) { if (empty($d[$f])) { http_response_code(400); echo json_encode(['error'=>"$f obrigatório"]); exit; } }

  $st = $pdo->prepare("INSERT INTO tarefas (titulo, descricao, data_limite, status, usuario_id, categoria_id) VALUES (:titulo,:descricao,:data_limite,:status,:usuario_id,:categoria_id)");
  $st->execute([
    'titulo' => $d['titulo'],
    'descricao' => $d['descricao'] ?? null,
    'data_limite' => $d['data_limite'] ?? null,
    'status' => $d['status'] ?? 'pendente',
    'usuario_id' => intval($d['usuario_id']),
    'categoria_id' => isset($d['categoria_id']) ? intval($d['categoria_id']) : null,
  ]);

  echo json_encode(['id' => intval($pdo->lastInsertId())]);
  exit;
}

if ($method === 'PUT') {
  $d = body_json();
  $id = intval($d['id'] ?? 0);
  if ($id <= 0) { http_response_code(400); echo json_encode(['error'=>'id obrigatório']); exit; }

  $st = $pdo->prepare("UPDATE tarefas SET titulo=:titulo, descricao=:descricao, data_limite=:data_limite, status=:status, categoria_id=:categoria_id WHERE id=:id");
  $st->execute([
    'id' => $id,
    'titulo' => $d['titulo'] ?? '',
    'descricao' => $d['descricao'] ?? null,
    'data_limite' => $d['data_limite'] ?? null,
    'status' => $d['status'] ?? 'pendente',
    'categoria_id' => isset($d['categoria_id']) ? intval($d['categoria_id']) : null,
  ]);

  echo json_encode(['ok' => true]);
  exit;
}

if ($method === 'DELETE') {
  // /tarefas.php?id=10
  $id = intval($_GET['id'] ?? 0);
  if ($id <= 0) { http_response_code(400); echo json_encode(['error'=>'id obrigatório']); exit; }
  $st = $pdo->prepare("DELETE FROM tarefas WHERE id=:id");
  $st->execute(['id'=>$id]);
  echo json_encode(['ok'=>true]);
  exit;
}

http_response_code(405);
echo json_encode(['error' => 'Método não suportado']);
